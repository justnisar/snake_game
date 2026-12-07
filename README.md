# Snake

This repository includes a browser-playable version of Snake for GitHub Pages.
Play online at <https://justnisar.github.io/snake_game/>.
Open `index.html` in a browser to play locally. Use the arrow keys or WASD on
desktop, or the on-screen direction buttons on a touch device.

## Publish on GitHub Pages

1. Push this repository to GitHub.
2. In the repository, open **Settings → Pages** and set the build and deployment
   source to **GitHub Actions**.
3. Run the **Deploy to GitHub Pages** workflow from the Actions tab, or push a
   commit to the `main` branch.
4. Open the Pages URL shown in the workflow run or in **Settings → Pages**.

The original Java Swing application remains in `src/`; GitHub Pages serves the
browser version from `index.html`.
