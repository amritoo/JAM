# How it works

JAM is a single-module Android app written in Java with XML layouts. Online mode uses Firebase, and offline mode uses Bluetooth Classic. There is no custom server.

## Code layout

All code is under [`app/src/main/java/app/jam/jam`](../app/src/main/java/app/jam/jam), grouped by feature.

| Package | Contents |
|---|---|
| (root) | `SplashActivity`, the first screen |
| `auth` | Sign in and account creation |
| `online` | Contacts, explore, friend requests and online chat |
| `offline` | Device scanning, Bluetooth connection and offline chat |
| `profile` | Viewing and editing profiles, changing the password |
| `settings`, `help`, `about` | Supporting screens |
| `data` | Data classes, plus `Constants` for Firebase paths, keys and timings |
| `methods` | Input checks, date picker and the `Cryptography` placeholder |

Screens talk to Firebase and Bluetooth directly. There is no separate repository or view-model layer.

## Screen flow

```mermaid
flowchart TD
    Splash["Splash (3 seconds)"] --> Login
    Login --> Create[Create account]
    Create --> Login
    Login -->|signed in or remembered| Online[Online home]
    Login -->|offline mode| Offline[Offline home]
    Online --> Contacts[My contacts]
    Online --> Explore
    Online --> Requests[Friend requests]
    Contacts --> OnlineChat[Online chat]
    Explore --> ViewProfile[View profile]
    Requests --> ViewProfile
    Online -->|go offline| Offline
    Offline -->|go online| Login
    Offline --> OfflineChat[Offline chat]
```

## Online mode

### Firebase services

| Service | Used for |
|---|---|
| Authentication | Email and password accounts, password reset |
| Realtime Database | Profiles, contacts, friend requests and messages |
| Storage | Profile pictures and pictures sent in chats |
| Analytics | Included as a dependency; the app logs no custom events |

### Realtime Database layout

```text
users/{userId}
    userName, about, work, address, birthDate, imageUri

friend_requests/{userId}/{otherUserId}
    requestType: "sent" | "received"

contacts/{userId}/{otherUserId}
    contacts: "saved"

messages/{userId}/{otherUserId}/{messageId}
    from, to, type ("text" | "image"), body, date, time,
    seen ("unseen" | "seen"), messageId, name (pictures only)
```

### Storage layout

```text
profile_images/{userId}
images/{date and time of upload}
```

Requests, contacts and messages are stored twice, once under each person. The app writes the two copies one after the other.

### Creating an account

1. Firebase Authentication creates the account.
2. The app saves the profile under `users`.
3. It adds the admin account as a contact on both sides and writes a welcome message. The admin's user ID is `CHILD_ADMIN_USER_ID` in [`Constants.java`](../app/src/main/java/app/jam/jam/data/Constants.java).

### Friend requests

Sending a request writes `sent` under the sender and `received` under the receiver. Accepting it adds each person to the other's contacts, then deletes both request entries.

### Sending a message

1. The app builds a message with the phone's current date and time.
2. For a picture, it first uploads the file to Storage and uses the download link as the message body.
3. It writes the message under the sender, then under the receiver.
4. The receiver's open chat screen listens for new entries and shows the message.
5. Showing an unseen message marks both copies as `seen`.

The message body passes through `Cryptography.encrypt()` and `decrypt()`, but these return the text unchanged. See [Limitations](LIMITATIONS.md#security-and-privacy).

## Offline mode

[`BluetoothChatService`](../app/src/main/java/app/jam/jam/offline/BluetoothChatService.java) manages the connection with three kinds of thread:

- **Accept** waits for an incoming connection.
- **Connect** tries to reach the chosen device.
- **Connected** sends and receives data once the devices are linked.

A chat goes like this:

1. Tapping a device opens the chat screen with its Bluetooth address.
2. The app tries to connect over an insecure RFCOMM socket. If that fails, it waits 0.3 seconds and tries again while the chat screen is open.
3. Once connected, it stops accepting other connections.
4. Messages are sent as plain text bytes and kept only in memory.
5. Closing the chat screen ends the connection.

Both phones must use the same service UUID, which is why both need JAM installed.

## Data kept on the phone

The app saves the **Remember me** choice and theme in a preferences file named `login_activity`. It does not store the password there; Firebase keeps the signed-in session.
