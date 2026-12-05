# Changelog — SI AI Chat

## v1.7
- New official logo (owner-supplied artwork): replaces the old drawn SI badge everywhere — app header, empty states, About screen, browser favicon, and the Android launcher icon

## v1.6
- Header simplified: only the logo and app name at the top, shown bigger — the language switch and connected-count chip were removed from the header
- Language now lives only in Settings (More → Settings & About → Language), where it already had a full English/বাংলা chooser
- Default language for new installs is now English (a saved choice on the device still wins)

## v1.5
- Desktop/wide-screen layout fixed: header, chat area, message box and bottom tab bar now share one centered column (880px) with aligned edges — in browser "Desktop site" mode the bottom chat bar no longer sits misaligned with the rest of the app
- Web version live on GitHub Pages: https://sofikulislam97.github.io/si-ai-chat/

## v1.4
- Account mode activated with the owner's Firebase project: email/password and Google sign-in live, cloud sync of chats, projects, skills and keys via Firestore

## v1.3
- Dual mode added: Guest mode + Account mode (Firebase email/password & Google sign-in, cloud sync of chats, projects, skills and keys; account activates when the owner's Firebase config is added)

## v1.2
- Free and Paid provider lists fully separated into two tabs (14 free + 8 paid)
- Custom providers: add your own OpenAI-compatible endpoint (name, base URL, key, model)

## v1.1
- Skills can be imported from a .zip file (every SKILL.md inside becomes a skill)

## v1.0
- First release: agent app with Chat, Projects, Skills, Connect (GitHub), fallback chain, 14 free providers, EN | বাংলা interface, SI branding
- Android APK (WebView wrapper), package com.si.freeaichat
