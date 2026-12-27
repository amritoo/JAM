# Features and options

What JAM can do, and where to find each option. See also [How it works](HOW_IT_WORKS.md) and [Limitations](LIMITATIONS.md).

## Online and offline modes

| | Online | Offline |
|---|---|---|
| Connection | Internet, through Firebase | Bluetooth Classic, device to device |
| Account needed | Yes | No |
| Text messages | Yes | Yes |
| Pictures | Yes | No |
| Message history | Kept in Firebase | Lost when the chat screen closes |
| "Seen" status | Yes | No |
| Who you can chat with | People in your contacts | One nearby device at a time, also running JAM |

## Account

- **Create an account** with a username, email address and password.
- **Sign in**, with an optional **Remember me** that skips the sign-in screen next time.
- **Recover password** through a reset email.
- **Change password** from your profile, after entering the current one.
- **Log out** from the online menu.
- **Start in offline mode instead** from the sign-in screen, without an account.

## Online mode

- **My contacts** lists your contacts. Tap one to open the chat.
- **Explore** lists all registered users. Tap one to view their profile and send a friend request.
- **Friend requests** (toolbar icon) lists requests you sent and received. Open one to accept, delete or cancel it.
- **Chat** sends text and pictures. You can crop a picture before sending it. Tap a picture message to load the picture.
- **Remove a contact** from the chat menu or from their profile.
- **JAM (Admin)** is added to every new account as a contact, for feedback.

## Offline mode

- **Scan** finds nearby Bluetooth devices. Paired devices are listed too.
- **Make discoverable** lets other devices find yours for 5 minutes.
- **Chat** opens when you tap a device. Both people need to open the chat with each other. The toolbar shows *Connecting…*, *Connected* or *Not connected*.

## Profile

You can set a picture, username, about, work, address and date of birth.

## Menus

| Screen | Options |
|---|---|
| Online | Friend requests, My profile, Go offline, Settings, Help, About us, Logout |
| Online chat | View profile, Unfriend, Help |
| Offline | Go online, Settings, Help, About us |

## Settings

| Option | What it does |
|---|---|
| Profile | Opens your profile. Hidden when you open Settings from offline mode |
| Theme | Switches between light and dark, and remembers your choice |
| Help | Opens the Help screen, which is [currently empty](LIMITATIONS.md#known-bugs) |
| Contact us | Shows how to reach the JAM team |

## Input limits

| Field | Rule |
|---|---|
| Username | 3–20 characters |
| Password | 6–20 characters, with at least one uppercase letter and one number |
| About | Up to 250 characters |
| Work | Up to 20 characters |
| Address | Up to 30 characters |
| Date of birth | Today or earlier |

The length limits are set in [`integers.xml`](../app/src/main/res/values/integers.xml).

## Permissions

| Permission | Used for |
|---|---|
| Internet | Online mode |
| Bluetooth, Bluetooth admin | Offline mode |
| Precise location | Finding nearby Bluetooth devices, which Android ties to location |
| Read and write storage | Choosing and cropping pictures |
