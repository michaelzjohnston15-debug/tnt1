# Everything Is TNT (Fabric 1.21.1)

Every time a player successfully breaks a block, vanilla Minecraft first performs the normal block break and drops. The mod then spawns a primed TNT entity at that block's position. The TNT uses Minecraft's normal fuse.

## Target
- Minecraft Java Edition 1.21.1
- Fabric Loader 0.16.10 or newer
- Java 21

## Build without installing anything locally (GitHub Actions)
1. Create a new GitHub repository.
2. Upload the contents of this folder to the repository (including the hidden `.github` folder).
3. Open the repository's **Actions** tab.
4. Select **Build Everything Is TNT** and click **Run workflow** (or wait for the upload/push build to finish).
5. Open the completed workflow run. Under **Artifacts**, download `everything-is-tnt-fabric-1.21.1`.
6. Extract the artifact ZIP and put `everything-is-tnt-1.0.0.jar` in the Fabric `mods` folder.

The workflow builds the mod on GitHub's runner; no local Gradle installation is needed.

## Local build (optional)
Requires JDK 21 and Gradle 8.10.2. Run `gradle build`; the JAR is created in `build/libs/`.

## Notes
- Intended for survival-mode block mining. Creative-mode block breaking does not normally produce drops.
- Test in a disposable world first: mining blocks can cause TNT explosions and terrain loss.
