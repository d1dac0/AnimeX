<p align="center">
  <img src="docs/assets/icon.png" width="104" alt="Anilili app icon" />
</p>

<h1 align="center">AnimeX</h1>

<p align="center">
  <strong>A personal, TV-first build of Anilili.</strong><br />
  Native Android TV and Fire TV playback, offline episodes, AniList and MyAnimeList sync —
  built, signed and published from this repository.
</p>

<p align="center">
  <a href="https://github.com/d1dac0/AnimeX/releases/latest"><img src="https://img.shields.io/github/v/release/d1dac0/AnimeX?style=flat-square&label=release&color=8979F2" alt="Latest GitHub release" /></a>
  <a href="https://github.com/d1dac0/AnimeX/releases"><img src="https://img.shields.io/github/downloads/d1dac0/AnimeX/total?style=flat-square&label=downloads&color=8979F2" alt="Total GitHub downloads" /></a>
  <img src="https://img.shields.io/badge/Android-5.1%2B-3DDC84?style=flat-square&logo=android&logoColor=white" alt="Android 5.1 and newer" />
  <img src="https://img.shields.io/badge/Kotlin-Native_UI-7F52FF?style=flat-square&logo=kotlin&logoColor=white" alt="Built with Kotlin" />
  <img src="https://img.shields.io/badge/Android_TV-Fire_TV-FF9900?style=flat-square&logo=amazonfiretv&logoColor=white" alt="Android TV and Fire TV" />
</p>

<p align="center">
  <a href="https://github.com/d1dac0/AnimeX/releases">All releases</a> ·
  <a href="https://github.com/d1dac0/AnimeX/issues">Report a problem</a>
</p>

---

## What this is

AnimeX is my personal fork of **Anilili**, the native Kotlin and Jetpack Compose anime client. This
repository builds, signs and publishes the Android TV and Fire TV flavour, and nothing else; it is
not the upstream project and does not pretend to be.

The app still installs as **Anilili** — that is the launcher name, the asset name in every release
(`Anilili_tv*.apk`) and what the in-app updater looks for — so this README keeps the name wherever
it means what lands on the device.

### What is different here

- **TV only.** The builds are `assembleTvDebug` and `assembleTvRelease`. The `mobile` flavour is
  still in the shared source, but this fork does not build, publish or verify it.
- **Releases are the update channel.** Every push to `main` builds a signed TV APK, publishes it
  with an `update.json` manifest, and broadcasts that manifest to the Nostr relays. The app's
  update check reads this repository's Releases, not a chat server.
- **Downloads are here.** The three TV APKs and the update manifest live on this repository's
  Releases page, built by the workflow in `.github/workflows/release.yml`.
- **Support happens here.** [Issues](https://github.com/d1dac0/AnimeX/issues), where you can report reproducible problems.

## Changes since the fork

This list covers user-facing changes since the fork's initial snapshot. For versioned downloads, see [GitHub Releases](https://github.com/d1dac0/AnimeX/releases).

### Privacy and account controls

- **Automatic usage reporting removed.** The release app used to send a daily usage ping without an opt-out. It no longer sends that ping. The fork also removed diagnostic collection, crash report prompts, ZIP sharing, the launcher shortcut, and the pairing trace panel. On launch, the updated app clears old app-private reporting data. [#112](https://github.com/d1dac0/AnimeX/pull/112)
- **Update checks respect the switch.** Turn off **Check for updates on launch** to stop automatic checks. You can still check manually in Settings. [#113](https://github.com/d1dac0/AnimeX/issues/113)
- **Hide Watched filters on the TV.** Browse keeps watched-title IDs on the device and loads more results as needed to fill the page. [#114](https://github.com/d1dac0/AnimeX/issues/114)
- **Choose what to sync when linking an account.** The app names the connected services and asks about episode progress and watchlist sync before it sends automatic sync updates. Existing links keep their settings. [#115](https://github.com/d1dac0/AnimeX/issues/115)
- **Background requests are explained in Settings.** Notification alerts can send saved title IDs to AniList to look up release dates. Announcements check Hugging Face and Nostr relays. Automatic DNS can send hostname lookups to Cloudflare or Google when the network blocks a source. [#116](https://github.com/d1dac0/AnimeX/issues/116)

### Home, library, and discovery

- **All in-progress shows are reachable.** Continue Watching scrolls through the full list. Cards show the next episode and its release countdown when available, with an AniList lookup for shows missing from the published schedule. [#2](https://github.com/d1dac0/AnimeX/pull/2), [#24](https://github.com/d1dac0/AnimeX/pull/24), [#28](https://github.com/d1dac0/AnimeX/pull/28)
- **Continue Watching follows playback.** It resumes the episode you actually played and keeps its final position, including when you leave during an episode. [#42](https://github.com/d1dac0/AnimeX/pull/42)
- **Top-scored anime by year.** The dashboard adds a configurable carousel that opens to the current year. Pick another year with the remote and browse qualifying AniList titles across formats. The existing Top rated row remains available. [#40](https://github.com/d1dac0/AnimeX/pull/40)
- **TV backups work without a save dialog.** Back up to a file writes to **Downloads/Anilili** when possible and shows the saved location. Restore can use a file picker. [#6](https://github.com/d1dac0/AnimeX/pull/6)
- **Phone sign-in is easier to find.** TVs now offer **Sign in from my phone** in Settings. The phone side requires a compatible phone build. [#10](https://github.com/d1dac0/AnimeX/pull/10)

### Playback and remote navigation

- **First press pauses.** Press D-pad Center over playing video to pause and show controls on both TV player paths. [#110](https://github.com/d1dac0/AnimeX/pull/110)
- **See the actual native playback quality.** A brief readout shows the resolution at startup and after the stream settles on a new quality. [#30](https://github.com/d1dac0/AnimeX/pull/30)
- **Playback recovers after the screensaver.** Leaving the TV player frees its decoder and buffer while retaining the episode and position. Returning restores the picture and honors whether playback was paused before leaving. [#104](https://github.com/d1dac0/AnimeX/pull/104), [#108](https://github.com/d1dac0/AnimeX/pull/108)
- **Back restores your place.** Home returns focus to the same title where possible, recovers when cards disappear, and lets Up reach the navigation bar without a spotlight. On leaving playback, Details focuses the episode that was playing, including after Next or autoplay. [#26](https://github.com/d1dac0/AnimeX/pull/26), [#93](https://github.com/d1dac0/AnimeX/pull/93), [#95](https://github.com/d1dac0/AnimeX/pull/95)
- **Details keeps its state.** Initial focus lands on Watch or a usable fallback. Tabs, episode ranges, Find, and rail positions survive navigation and newly arriving episodes. Back closes Find and returns to its chip. [#96](https://github.com/d1dac0/AnimeX/pull/96)
- **List status dialogs stay usable while saving.** Focus stays on the selected action, and Back can close the dialog while the save finishes. [#94](https://github.com/d1dac0/AnimeX/pull/94)

### TV performance and reliability

- **Less work while moving through Home and Details.** Artwork waits for focus to settle where appropriate, and lower-powered TVs use lighter visual effects. The year picker opens at the selected year, and long season download lists render as you scroll. [#102](https://github.com/d1dac0/AnimeX/pull/102), [#103](https://github.com/d1dac0/AnimeX/pull/103), [#106](https://github.com/d1dac0/AnimeX/pull/106)
- **Lighter startup and playback.** The app can skip the video intro on episode links and lower-powered TVs. Account loading, artwork caches, library saves, and provider setup do less work on the UI thread or retain less memory. Offline progress saves and player controls cause fewer redraws. [#94](https://github.com/d1dac0/AnimeX/pull/94), [#95](https://github.com/d1dac0/AnimeX/pull/95), [#97](https://github.com/d1dac0/AnimeX/pull/97), [#98](https://github.com/d1dac0/AnimeX/pull/98), [#100](https://github.com/d1dac0/AnimeX/pull/100), [#101](https://github.com/d1dac0/AnimeX/pull/101), [#104](https://github.com/d1dac0/AnimeX/pull/104), [#105](https://github.com/d1dac0/AnimeX/pull/105)
- **Background work yields to playback.** MP4 exports and release refreshes defer while watching. External playback releases idle proxy connections and uses a separate notification from downloads. AniList notification polling runs only when enabled and signed in, and release sync uses narrower account requests. [#92](https://github.com/d1dac0/AnimeX/pull/92), [#99](https://github.com/d1dac0/AnimeX/pull/99), [#104](https://github.com/d1dac0/AnimeX/pull/104)
- **Embedded playback and sign-in recover more gracefully.** Failed web players can reopen a fresh view, sign-in offers Retry if its web page stops, and background provider checks avoid interrupting playback with Cloudflare prompts. [#91](https://github.com/d1dac0/AnimeX/pull/91)

### Downloads and updates

- **This fork publishes Android TV and Fire TV builds on GitHub.** Releases include a universal APK and smaller ARM builds. The in-app updater follows this fork's signed release manifest, with Nostr relay fallback. The project page and install instructions point to the fork's releases. [#12](https://github.com/d1dac0/AnimeX/pull/12), [#32](https://github.com/d1dac0/AnimeX/pull/32), [#34](https://github.com/d1dac0/AnimeX/pull/34)

## TV experience

<table>
  <tr>
    <th width="50%">A cinematic, remote-friendly home</th>
    <th width="50%">Details and episodes side by side</th>
  </tr>
  <tr>
    <td><a href="showcase/tv/home.webp"><img src="showcase/tv/home.webp" width="100%" alt="Anilili home screen on Android TV" /></a></td>
    <td><a href="showcase/tv/details.webp"><img src="showcase/tv/details.webp" width="100%" alt="Anilili anime details and episode list on Android TV" /></a></td>
  </tr>
</table>

<p align="center">
  <strong>Fullscreen playback designed around D-pad controls</strong><br /><br />
  <a href="showcase/tv/player.webp"><img src="showcase/tv/player.webp" width="92%" alt="Anilili fullscreen Android TV player controls" /></a>
</p>

| Watch your way | Your anime, in sync | Built for the couch |
| --- | --- | --- |
| Native Media3 playback, multiple sources, subtitles, skip intro/outro, quality selection, and offline episodes. | Sign in with AniList or MyAnimeList, update your list from the player, resume episodes, and optionally sync watched progress. | Large-screen layouts, D-pad navigation, visible focus states, TV-safe spacing, and player controls designed for a remote. |

## Highlights

- **Multiple streaming sources:** automatic discovery and fallback across Miruro's providers (native
  and iframe embeds) and Anivexa-backed providers, with server priority and sub/dub filtering.
- **Native video player:** Media3 playback with quality selection, audio tracks, provider captions,
  manual subtitle-file import, optional free OpenSubtitles search, caption styling and timing,
  playback speed, and content scaling. A **quality readout** names the resolution — 4K, 1080p,
  720p — for a few seconds when an episode starts and again whenever adaptive playback changes it,
  without pausing or taking the remote.
- **Offline viewing:** background episode downloads, bulk season downloads, external subtitles,
  progress notifications, offline playback, and optional MP4 export to `Downloads/Anilili/`.
- **AniList and MyAnimeList:** optional login, list views, Add to My List from the player, resume
  positions, and watched-episode progress sync.
- **TV-first controls:** D-pad navigation, focus that comes back to the card you left on Home, skip
  intro/outro with a visible countdown, an episode drawer, next/previous navigation, and a sleep
  timer that pauses after a set time or when the episode ends.
- **Continue Watching that keeps up:** every show in progress rather than the first twelve,
  next-episode countdowns for titles the published schedule misses, and resume positions.
- **Backup and restore:** save every setting, your saved anime and Continue Watching to one JSON
  file, and restore it on another device or after a reinstall. Logins can travel too, sealed under a
  passphrase you choose: AniList and OpenSubtitles as themselves, MyAnimeList as a one-time sign-in
  the restoring device redeems for a session of its own. Without the passphrase the file signs
  nobody in.
- **Updates from this repository:** the app checks Releases, verifies a signed manifest, and falls
  back to the Nostr relays carrying the same event. Settings → Check for updates.

The phone half of TV sign-in pairing — a television shows a code, a phone signs in and hands the
session over — is in the source, but it needs the `mobile` flavour to be built. This fork publishes
none, so the TV-side pairing screens in Settings work only with a phone build you make yourself;
the protocol is implemented and unit-tested, but has not yet been run across two real devices.

<details>
  <summary><strong>Streaming providers</strong></summary>

Anilili can resolve episodes from Miruro, Senshi, AniBD, AniKoto, KickAssAnime, AllAnime,
AnimeKai, ReAnime, AniZone, AnimeGG, AniNeko, 2DHive, RareAnimes, and additional compatible
sources. Availability can vary by title, language, region, and provider uptime.

</details>

## Install

1. Open [Releases](https://github.com/d1dac0/AnimeX/releases/latest) on the device or on a computer.
2. Download one of the three TV APKs.
3. Sideload it: `adb install Anilili_tv.apk`, a file manager on the TV, or — on Fire TV — the
   Downloader app pointed at the release URL.
4. Launch Anilili. Signing in to AniList or MyAnimeList is optional.

| APK | Best for |
| --- | --- |
| `Anilili_tv.apk` | **Recommended.** Universal TV build. |
| `Anilili_tv_arm64-v8a.apk` | Smaller download for 64-bit TV boxes and newer Fire TV sticks. |
| `Anilili_tv_armeabi-v7a.apk` | Older 32-bit Fire OS sticks. |

**Compatibility:** Android 5.1 / Fire OS 5 (API 22) or newer.

Every release is a TV build, so there is no phone APK on the Releases page. The `mobile` flavour can
still be built from this source; see below.

## Updates

Merging to `main` publishes a release. Nobody edits a version number by hand.

`.github/workflows/release.yml` runs on every push to `main` and:

1. Numbers the build from the run: `appVersionCode = 96 + run`, `appVersionName = 0.1.(84 + run)`.
2. Builds `:app:assembleTvRelease` with the release keystore from the repository secrets.
3. Creates a **draft** GitHub release with `Anilili_tv.apk`, `Anilili_tv_arm64-v8a.apk` and
   `Anilili_tv_armeabi-v7a.apk`.
4. Signs the update manifest with `scripts/nostr_update.py` and attaches it as `update.json`.
5. Publishes the release, then broadcasts the same signed event to the Nostr relays. A relay
   refusing the event is fine; the release copy is authoritative.

The app reads
`https://github.com/d1dac0/AnimeX/releases/latest/download/update.json`, verifies the signature
against the public key built into the app, and compares build numbers — which is why a rebuild with
an unchanged version name still reaches an install, quietly. If GitHub is unreachable, the relays
carrying the same event are the fallback. Automatic checks run at launch when **Check for updates
on launch** is enabled. To check manually, open Settings → **Check for updates**.

A run that fails after the draft is created leaves a draft behind rather than a half-published
release, so a broken build never becomes the "latest" the updater reads.

## Build from source

<details>
  <summary>Developer setup and release notes</summary>

### Requirements

- JDK 17
- Android SDK API 36 (build tools 35.0.1), or Android Studio
- Gradle 8.13 when building without the included wrapper

### Build

This fork builds the TV flavour only:

```bash
./gradlew :app:assembleTvDebug
./gradlew :app:assembleTvRelease
./gradlew :app:testTvDebugUnitTest
```

On Windows, use `gradlew.bat` with the same tasks.

`gradle.properties` enables the configuration cache. Do not pass `--no-configuration-cache`: a build
prints `Configuration cache entry stored` once and `Reusing configuration cache` afterwards, and a
failure there is a build-script bug rather than a reason for the flag.

Online subtitle search is optional. Register a free API consumer at OpenSubtitles.com and provide
its key outside the checkout, either as `openSubtitlesApiKey=...` in your Gradle user properties
(`~/.gradle/gradle.properties`) or through the `OPEN_SUBTITLES_API_KEY` environment variable.
Never commit the key. Viewers sign in once under Settings with their own free OpenSubtitles.com
account. Builds without a consumer key still support manual SRT, VTT, ASS, SSA, TTML, and XML
subtitle import. Episode stills the CDN has not caught up with can be fetched from TMDB the same
way, through `tmdbReadToken` or `TMDB_READ_TOKEN`.

### Signing keys

`anilili-release.jks` signs every release APK and `nostr-update-key.properties` signs the update
manifest; CI reads both from repository secrets. Both are gitignored, which also means nothing
restores them if the working tree is lost.

**They are irreplaceable.** Android refuses an update signed with a different key, so losing the
keystore strands every existing install permanently, and the shipped apps accept only manifests
signed by that Nostr key. Keep backups off this machine.

### Project map

| Path | Purpose |
| --- | --- |
| `app/src/main/java/com/anilili/data` | Models, provider catalog, storage, and sync |
| `app/src/main/java/com/anilili/data/remote` | AniList, MAL, Miruro, and provider clients |
| `app/src/main/java/com/anilili/playback` | Media3 session, downloads, and update services |
| `app/src/main/java/com/anilili/ui` | Compose screens and the player |
| `showcase/tv` | The TV screenshots used in this README |
| `scripts/nostr_update.py` | Signs and publishes the update manifest |
| `.github/workflows/release.yml` | Builds, signs, and publishes every merge to `main` |
| `docs/` | Protocol notes and the static project page |

</details>

## Community and support

Support is [GitHub Issues](https://github.com/d1dac0/AnimeX/issues), which is also where release
notes and provider-status discussions belong. For a reproducible bug, include the app version, device model, and steps to reproduce it.

## License and disclaimer

AnimeX is a personal and educational fork of Anilili, released under the same **MIT No Attribution**
license — see [LICENSE](LICENSE); the upstream copyright is with its author. It is not affiliated
with AniList, MyAnimeList, or any streaming provider. The app hosts no video content; streams are
resolved from third-party providers at playback time. Availability and legality can vary by region,
and users are responsible for following the laws and terms that apply to them.
