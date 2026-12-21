# CART3R GILLA MENU — Android project

This is a starter Android project for a standalone Quest-style menu interface.

## Important limitation
This app is a visual/controller-input demo only. It does **not** connect to, inject into, or modify GILLA VR. The Long Arms, Speed Boost, Pull Mod, Webster, wall-walking and web-trap switches are interface placeholders until a supported game mod/API exists.

## Build without owning a computer
1. Create a GitHub repository.
2. Upload the contents of this ZIP (extract it first; upload the folders and files, not the ZIP itself).
3. Make sure `.github/workflows/build-apk.yml` is included.
4. Open the repository's **Actions** tab.
5. Select **Build CART3R GILLA MENU APK** and run the workflow (or push to `main`).
6. When it finishes, open the run and download the `CART3R-GILLA-MENU-APK` artifact.
7. The APK inside the artifact is `app-debug.apk`.

The build workflow uses GitHub's hosted runner, so a computer is not required to compile it. GitHub's website may be easier to use in Safari with **Request Desktop Website** enabled.

## Project settings
- Package: `com.cart3r.gillamenu`
- Minimum Android: API 29
- Target Android: API 32
- Build: debug APK
