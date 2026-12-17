# OneDroid architecture

OneDroid is one Android host app with multiple guest-system backends. It is not
a ROM flasher and it does not turn every firmware archive into a bootable
system merely by extracting it.

## Platform families

| Platform | Firmware intake | Execution backend | Current source status |
|---|---|---|---|
| iOS | IPSW | iDroid `ikernel` / `fwprep` | Imported as a source submodule; app wiring remains in progress |
| Nothing OS | Android OTA / factory package | OneOS Android guest pipeline | Existing OneOS profiles |
| OxygenOS | Android OTA / factory package | OneOS Android guest pipeline | Existing OxygenOS 16 profile(s) |
| HyperOS | Android OTA / factory package | OneOS Android guest pipeline | Existing HyperOS profiles |
| Stock Android / Pixel | Factory image / OTA / GSI | OneOS Android guest pipeline | Existing Pixel guest profiles |
| OriginOS | Android OTA / factory package | OneOS Android guest pipeline | Existing OriginOS 7 profile |
| ColorOS | Android OTA / factory package | OneOS Android guest pipeline | Existing ColorOS 17 profiles |

The canonical platform-family registry lives in
`app-android/core/model/.../OneDroidPlatforms.kt`. Concrete image IDs,
hashes, device profiles, and compatibility reports remain in the existing
OneOS image catalogue. A family entry is not a promise that every release or
regional build works on every device.

## Two execution models, one app

### Android guest backend

The existing OneOS path starts a second Android userspace alongside the
host system. It relies on its current container/switcher implementation,
device profiles, prepared guest images, and root integration. It currently
requires root on supported devices. This backend handles Nothing OS,
OxygenOS, HyperOS, Pixel/stock Android, OriginOS, and ColorOS profiles.

### iOS backend

The iDroid source is pinned at `modules/idroid` as a Git submodule. It
provides a separate execution model: `ikernel` implements the XNU-facing
kernel interfaces used by iOS userspace, while `fwprep` prepares user-supplied
IPSW firmware. It is not an Android guest and must not be sent through the
OneOS Android image staging scripts.

The iDroid Android app currently owns its firmware setup, process lifecycle,
display/audio links, and native build. The next integration work is to expose
those services behind OneDroid's backend contract and embed its panel/setup
flows in the OneDroid host app. Until that is done, the submodule is a source
import, not a claim that iOS already boots from the OneDroid APK.

## Firmware intake contract

Every importer must:
1. Identify the package format and target device/build before extraction.
2. Validate manifests, hashes, signatures where available, and required
   partitions before staging anything.
3. Keep each platform's preparation pipeline isolated. IPSW/APFS/AEA handling
   belongs to `fwprep`; Android OTA, factory-image, and GSI handling belongs
   to the Android guest pipeline.
4. Refuse unknown or mismatched device/build combinations rather than
   guessing a compatible image.
5. Keep firmware supplied by the user or downloaded from the platform's
   official source. OneDroid does not redistribute proprietary OS firmware.

## Licensing

The OneOS-derived Android guest code retains its Apache-2.0 notices. The iDroid
submodule retains its GPL-3.0-or-later license and its own third-party notices.
Do not combine, relicense, or remove notices from either codebase. The
submodule's source and history remain independently traceable.
