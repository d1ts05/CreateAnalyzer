# Create Analyzer (Lite + Config) — Blueprint

**Target:** Minecraft 1.21.1 · NeoForge 21.1.x · Client-only · Optional Create integration  
**Mod ID:** `createanalyzer` · **License:** MIT

## 1) Scope & Goals
- HUD ringan untuk metrik Create: RPM, stress (perkiraan), node count.
- Client-only, zero server dep.
- Konfigurasi in‑game via Mods > Create Analyzer > Config (fallback: file config).
- Performa aman: sampling ringan, cache, no world scans mahal.

## 2) Fitur
- Overlay HUD: mini card modular (pojok layar), bisa di-resize/drag, theme terang/gelap.
- Toggle per-metrik (RPM / Stress / Nodes).
- Preset layout: Compact, Detailed.
- Keybind: toggle HUD, cycle preset.
- Opsional: baca data Create bila hadir; kalau tidak, tampilkan only-vanilla safe defaults.

## 3) Arsitektur
- `com.zivalez.createanalyzer.CreateAnalyzer` — Entrypoint mod, init client, register keybind & overlay.
- `com.zivalez.createanalyzer.config.ClientConfig` — Muat/simpan config (JSON5/YACL optional nanti).
- `...hud.*` — Widget HUD & renderer (batched draw, no alloc hot-path).
- `...compat.create.*` — Adapter Create (akses aman; hard-optional).

Event utama:
- Client setup → register overlay + keybind.
- Tick render overlay pada fase `RenderGuiOverlayEvent` (atau equivalent).

## 4) Compat & Keamanan
- Soft/optional dep ke Create: jangan crash bila absent.
- Hindari akses mixin ke internal Create; gunakan API publik jika ada, selebihnya via guard `Class.forName` + try/catch.
- Connector/Fabric mods diabaikan; tidak gunakan hook Fabric langsung.

## 5) Konfigurasi
- Lokasi: `config/createanalyzer-client.json5` (atau sesuai loader lib yang dipilih).
- Opsi inti:
  - `enabled` (bool), `scale` (float 0.5–2.0), `theme` ("dark"|"light"),
  - `position` (x,y anchor), `showRPM`, `showStress`, `showNodes` (bool).

## 6) Build
- `minecraft_version=1.21.1`
- `neoforge_version=21.1.62+` (dev), rilis diuji 21.1.209
- `mappings_channel=official`, `mappings_version=1.21.1`
- Java 21

## 7) Distribusi
- `mods.toml`: client-only, Create optional; version `${file.jarVersion}`.
- JAR menandai `CLIENT` side.

## 8) Roadmap Singkat
- v0.3.x: HUD dasar + config.
- v0.4.x: YACL config screen.
- v0.5.x: Overlay editor drag & snap.
