# Design: Blade & Brush (Night ink)

Phase 2 result: the name, the look and every screen, on desktop, tablet and phone. The designs are in the Figma file [Blade & Brush — Night ink](https://www.figma.com/design/DUYYjyej8cFLeuGVsY4EBW) (cover, design system, 33 desktop, 26 tablet and 26 phone screens in auto layout, linked as a clickable prototype; rebuilt from the finished website in November 2026, see *Figma file* below) and on the [Superdesign canvas](https://superdesign.dev/teams/8ec3288e-9c5a-4a88-8731-efaeb2ddbf11/projects/e0468592-9861-4477-b38c-86058735e3b9), where they were made. This page records the decisions; the customer website was built from them in phase 4 (see [The website](#the-website-phase-4)).

**Blade & Brush** is a fictional traditional Japanese tattoo studio in central Sofia, open Tuesday to Sunday, 11:00 to 20:00, closed on Monday. Three artists: Kai (bold traditional colour), Dario (black and grey, ink wash) and Nika (fine line). All text is in English.

## How the look was chosen

1. The first brief ([figma-make-prompt-blade-and-brush.md](figma-make-prompt-blade-and-brush.md)) produced a Figma Make prototype on light washi paper.
2. Three variations of the home page were compared. **Night ink** was chosen: the same paper, ink and red, but the page is black and everything people read or fill in sits on a sheet of paper pinned to it.
3. A design critique led to fixes: visible keyboard focus, stronger input borders, 44px targets, 14px minimum text, the night painting on every page banner, a slim footer during booking, and the missing dialogs.
4. A review in November 2026 checked every page at 1440, 1024, 834, 768 and 390px and fixed what it found:
   - The header links overlapped the logo between 768 and 1023px: tablets now use the menu button, like phones.
   - On a 1440 × 900 laptop the hero painting pushed both buttons below the first screen: the painting's height now leaves room for the title and buttons.
   - Artist seals on black were a red outline letter (3.2:1): on black they are filled red with a paper letter (5.4:1).
   - Links in the footer, text links and small buttons were 21 to 32px tall on touch screens: all are 44px now.
   - The day labels, file names, photo captions and staff labels were 13px: now 14px.
   - Tablets showed two very large flash designs a row: now three. The tablet footer puts the brand on its own row above three columns.
   - Headings no longer skip a level (footer titles are h2, the flash grid has a hidden h2), and the developer note with test booking codes is gone from Manage a booking.

Where Night ink and the first brief disagree, Night ink wins: the page background is black, not paper.

## Colour

| Token | Value | Use |
|---|---|---|
| sumi | `#080707` | page background |
| paper | `#F5E4D2` | text on black, flash sheets, scrolls, slips |
| paper-light | `#FBF2E8` | tiles, panels and inputs on paper |
| paper-on-sumi-soft | `rgba(245, 228, 210, .74)` | secondary text on black (8.9:1) |
| rule-night | `rgba(245, 228, 210, .22)` | thin lines on black |
| ink | `#201E1A` | text and outlines on paper |
| ink-soft | `#4A453D` | secondary text on paper |
| mist | `#8C877C` | lines and borders on paper, never text |
| red | `#B92423` | primary buttons, the seal, stamps, errors |
| wood | `#5A4330` to `#22190F` | scroll rods |

Red has one job: actions, the seal and stamps. Never use red for text on black (3.2:1 is too low); a paper label with a red bar beside it works instead, and an artist seal on black is filled red with a paper letter (5.4:1). Input borders on black use paper at 50% opacity (4.5:1), above the 3:1 that borders need.

## Breakpoints

| Width | Name | What changes |
|---|---|---|
| 1024px and up | Desktop | Header links, flash in four columns, staff sidebar |
| 768 to 1023px | Tablet | Menu button instead of the header links, flash in three columns, footer brand on its own row |
| up to 767px | Phone | One column, flash as rows with the picture on the left, bottom-sheet dialogs, staff top bar and the calendar as a list of days |

## Type

- Headings: Zen Old Mincho 600 and 900. Body and interface: Zen Kaku Gothic New 400, 500 and 700.
- Body 17px on desktop and 16px on phones, line-height 1.5. Nothing smaller than 14px. (The design CSS says 1.65, but the design pages loaded Tailwind's older reset after it, which put the body back to 1.5; every screen was drawn and approved at 1.5, so the website uses 1.5.)
- h1 56px / 38px on phones, h2 36px / 28px, h3 24px / 20px.
- Prices, times and booking codes use tabular numbers.
- Sentence case everywhere. No Japanese characters, no labels above headings, no arrows added to button text.

## Rules

- Square corners and no drop shadows. The only round shapes are the scroll-rod ends and the nail a scroll hangs from.
- Nothing is written on top of the paintings.
- Every button, link and field is at least 44px tall.
- Keyboard focus: a 2px paper outline on black, a 2px ink outline on paper, 3px offset.
- Text contrast: paper on black 16.2:1, soft paper on black 8.9:1, ink on paper-light 15:1, ink-soft on paper-light 8.6:1 (7.7:1 on paper).

## Building blocks

- **Header:** the BB seal and wordmark, links, and a red Book button. On tablets and phones the links move into a menu (large links, the tattoo machine drawing, opening hours and a call button).
- **Page title:** the title and a line under it. Flash, Aftercare and Not found hang a scroll beside the title (see the changes below); the drawn 150px banner strip is no longer used.
- **Flash sheet:** a paper sheet pinned at its top corners with two brass pins, with a double ink border. Desktop shows a grid of tiles; phones show one design per row with the picture on the left.
- **Hanging scroll:** an artist's name written vertically, a signature piece and the artist's seal. Artists never have portrait photos. Hung as a plain wall scroll, the same as the page-title scrolls (see the changes below).
- **Slip:** a paper panel with a double border for forms, booking summaries and dialogs.
- **Stamps:** red rotated stamps for customer statuses ("Deposit paid"), flat outlined labels in the staff tables.
- **Booking steps:** a numbered step bar (only the numbers and the current step's name on phones) and a slim footer with the phone number, so nothing pulls people away mid-booking.
- **Dialogs:** a paper slip over dimmed black; on phones it slides up from the bottom with full-width buttons.
- **Staff area:** the same colours with no paintings. Sidebar on desktop, a top bar with tabs on phones; the calendar becomes a list of days on phones and details open as full-height panels.

## Images

| Image | Where it's used | File |
|---|---|---|
| Night torii painting | home hero (the only painting on the site) | `client/public/images/hero-night.webp` (found online) |
| Flash drawings | the twelve sample designs | `client/public/images/flash` (found online) |
| Photos of finished tattoos | Recent work and the artists' Work | `client/public/images/work` (collected from Pinterest) |
| Artists' signature pieces | the artists' scrolls | `client/public/images/artists` (AI-generated) |
| Scroll pictures (the studio scroll: the BB seal and the name; pagoda; stone lantern) | the studio scroll on Aftercare; the pagoda on Not found (the lantern is kept but unused) | drawn in code, `client/src/components/ScrollArt.tsx` |
| Tattoo machine | beside the Flash page title, and in the phone menu | drawn in code, `client/src/components/TattooMachine.tsx` |
| BB seal | logo, favicon source, confirmation stamp | `client/public/images/seal-bb.png` |

Each shipped picture has a small WebP copy in a `small/` folder for lists and cards. Pictures staff upload go to Cloudinary.

## Screens

Phone designs were made for the customer pages and for the staff pages artists use on the go. The admin pages are desktop only. The tablet versions of the same screens are in the Figma file only.

| Screen | Route | Desktop | Phone |
|---|---|---|---|
| Home | `/` | [open](https://p.superdesign.dev/draft/40f3bb32-dd7e-42c4-892a-239530547bed) | [open](https://p.superdesign.dev/draft/9e9fed6a-0010-4e9c-b0be-0769f13ad30f) |
| Phone menu (open) | `/ (menu)` | none | [open](https://p.superdesign.dev/draft/ae86995b-eedf-41d1-8769-02f84feabbe9) |
| Flash gallery | `/flash` | [open](https://p.superdesign.dev/draft/bbd4b1d7-ed6a-43f0-b185-334aa3e14673) | [open](https://p.superdesign.dev/draft/faa89ed8-dc9d-4b3f-a22f-d5cae4466c03) |
| Artists | `/artists` | [open](https://p.superdesign.dev/draft/f7703e7d-4d35-46b5-81dc-0cd7daf67991) | [open](https://p.superdesign.dev/draft/97064144-6445-4a6e-a66c-f0ffa40673d4) |
| Artist page (Kai) | `/artists/:name` | [open](https://p.superdesign.dev/draft/f9c98920-ed54-4252-be9d-d4a37b613643) | [open](https://p.superdesign.dev/draft/342f12ef-c506-4ed6-8e90-e27037ff3b95) |
| Aftercare | `/aftercare` | [open](https://p.superdesign.dev/draft/d7b124d6-7fc0-4519-a133-b7c272f1bee4) | [open](https://p.superdesign.dev/draft/917d0457-afeb-4a0e-840f-5321963bebab) |
| Book: choose | `/book/choose` | [open](https://p.superdesign.dev/draft/6d960f99-ff4e-4a51-8929-18d922f3b107) | [open](https://p.superdesign.dev/draft/aa128b9f-6c22-451c-9c02-0e2394f415a4) |
| Book: time | `/book/time` | [open](https://p.superdesign.dev/draft/05dea13a-629d-41ba-adbc-823404d83797) | [open](https://p.superdesign.dev/draft/aa23292c-81b8-49d7-ad0b-1a7cedcb1b10) |
| Book: details | `/book/details` | [open](https://p.superdesign.dev/draft/2389c70d-3580-47a6-8a3f-425d93d2fdf3) | [open](https://p.superdesign.dev/draft/4af2f650-3ac7-455a-b6f7-3c67fc1901ae) |
| Book: deposit | `/book/deposit` | [open](https://p.superdesign.dev/draft/ef757ee7-dc7a-4fea-9d96-2e516479c822) | [open](https://p.superdesign.dev/draft/3cecc202-eb02-45e6-a8fd-29639c1ec4e3) |
| Booking confirmed | `/booking/confirmed` | [open](https://p.superdesign.dev/draft/823debe0-dfef-424b-b89e-8c4d82e30a7a) | [open](https://p.superdesign.dev/draft/313e1436-1c85-40e1-8ac1-461a38bf4ffb) |
| Manage a booking | `/manage` | [open](https://p.superdesign.dev/draft/a889483f-e5bd-4c43-a159-f41ccc3aeec3) | [open](https://p.superdesign.dev/draft/71a1e6b5-c0a3-484c-88b4-38d082c3b016) |
| Cancel dialog (under 48 hours) | `/manage` | [open](https://p.superdesign.dev/draft/0eef3eb3-7a01-4fc4-9bf5-2d3d27a7b608) | [open](https://p.superdesign.dev/draft/1979f330-c1ec-4c3a-85bd-a897d4b8d104) |
| My account | `/account` | [open](https://p.superdesign.dev/draft/77ac35ae-9cb3-42b7-ac1b-23e44252d959) | [open](https://p.superdesign.dev/draft/2a76c20b-6976-4da2-a354-1d506369ec42) |
| Review dialog | `/account` | [open](https://p.superdesign.dev/draft/252ae94f-e7f4-4ff2-b7ce-710506466082) | [open](https://p.superdesign.dev/draft/816fe157-cdba-4efa-8832-2250d4099d31) |
| Delete account dialog | `/account` | [open](https://p.superdesign.dev/draft/e6d76f5b-5099-4743-8fa8-5705fcaf7f08) | [open](https://p.superdesign.dev/draft/bd836063-287e-45fc-ba15-5bc80f7fe6fa) |
| Sign in | `/account/sign-in` | [open](https://p.superdesign.dev/draft/788a4d52-2da0-4e53-942a-6b58cdd16563) | [open](https://p.superdesign.dev/draft/7afcb9a3-ebab-4d13-a7e2-c522906721bf) |
| Register | `/account/register` | [open](https://p.superdesign.dev/draft/379a0d1a-5fc7-4165-b6cc-be4d8fb5f99c) | [open](https://p.superdesign.dev/draft/26380da0-cbaa-45ee-89bd-0ab593524f2e) |
| Not found | `*` | [open](https://p.superdesign.dev/draft/40ea4d28-3e93-46f7-86e8-c3ce3e23b9bf) | [open](https://p.superdesign.dev/draft/0397fef2-47d4-48cb-aad9-537e471146b1) |
| Image credits | `/credits` | [open](https://p.superdesign.dev/draft/5d023386-4fd0-45af-ad5d-f281891f30aa) | [open](https://p.superdesign.dev/draft/fadddc7f-7a10-4e0d-a6a3-c8f4cb5caebf) |
| Staff sign-in | `/staff/sign-in` | [open](https://p.superdesign.dev/draft/eac8eec2-303d-4272-b431-4f2e6da339c2) | [open](https://p.superdesign.dev/draft/20ba4301-5b11-4543-8041-867bd88c4ee9) |
| My calendar | `/staff/calendar` | [open](https://p.superdesign.dev/draft/27f22742-9565-4598-92d9-db92037d00b9) | [open](https://p.superdesign.dev/draft/7e58dbe1-0680-4df4-9614-437718ccaa55) |
| Booking details panel | `/staff/calendar` | [open](https://p.superdesign.dev/draft/27f22742-9565-4598-92d9-db92037d00b9) | [open](https://p.superdesign.dev/draft/de62cb77-8711-40ad-bfca-b4d9255cac88) |
| Reserve time panel | `/staff/calendar` | [open](https://p.superdesign.dev/draft/684a0459-cb48-4f76-bc49-a7950190c208) | [open](https://p.superdesign.dev/draft/0dd4481b-c062-46b9-abee-5afb69502443) |
| My hours | `/staff/hours` | [open](https://p.superdesign.dev/draft/5df14fd0-4f8c-4377-bd4b-e2412fc6d911) | none |
| My flash and work | `/staff/flash` | [open](https://p.superdesign.dev/draft/4e1926e8-b176-447a-87ef-d2788153693e) | none |
| Admin: bookings | `/admin/bookings` | [open](https://p.superdesign.dev/draft/27136147-d6ea-4296-ad05-b171d4ee0e14) | none |
| Admin: flash catalogue | `/admin/flash` | [open](https://p.superdesign.dev/draft/4ef8ff9b-8e21-4805-9f0e-eb61276c33bb) | none |
| Admin: artists | `/admin/artists` | [open](https://p.superdesign.dev/draft/935074a7-e732-4b31-8499-415dad8af01f) | none |
| Admin: reviews | `/admin/reviews` | [open](https://p.superdesign.dev/draft/86a58230-1294-4524-80a4-713520b0417a) | none |
| Admin: messages | `/admin/messages` | [open](https://p.superdesign.dev/draft/58c7ea67-9bca-48b2-90bd-b87127bff1ec) | none |
| Admin: users | `/admin/users` | [open](https://p.superdesign.dev/draft/4444bf7f-dd33-47a0-bef8-9d6decc9afde) | none |

## Source files

The canvas holds every version of every screen. The hand-written HTML behind the drafts, and the script that builds and imports them, are in `design-export-blade-and-brush/.superdesign/tmp/` (git-ignored, on this computer only):

- `night-ink-v4.html`: the home page and the shared styles
- `build.cjs` with `pages-booking.cjs`, `pages-account.cjs` and `pages-staff.cjs`: every other page
- `phone.cjs`: the phone layouts

- `fixes.cjs`: the November 2026 review fixes and the tablet layout

`node build.cjs` rebuilds the desktop pages, `node build.cjs --phone` the phone pages; add `--import` to send them to the canvas. `node build.cjs --all` writes one responsive file per screen into `pages-all/`, which the Figma build uses at every width.

The Figma screens were first built from those pages, and in November 2026 rebuilt from the finished website itself, by the scripts in `figma-build/` (`run-site.js` opens each screen of the website in sample mode, signs in, steps through the booking and opens the dialogs, then measures it with `spec.js`):

- `screens.cjs`: the list of screens per width and which ones are dialogs or panels
- `spec.js`: renders a page in the browser and describes its layout: flex rows and columns become auto layout, grids become rows of equal columns, and each box keeps its padding, spacing and fill, hug or fixed size
- `builder.js`: runs inside Figma and builds the frames from that description, binds colours to the variables, applies the text styles, places Button, Artist seal, Stamp and Logo instances, and turns links and buttons into prototype connections
- `pack.cjs`, `jobs.cjs` and `changed.cjs`: pack the descriptions into the upload that the builder reads

**Figma file:**

- **Design system:** the colour variables (named like the CSS variables, e.g. `text/on-sumi-soft` is `var(--paper-on-sumi-soft)`), 14 text styles and the components: Button, Artist seal (outline on paper, filled on black), Stamp, Text field, Logo and Flash tile.
- **Desktop · 1440, Tablet · 834, Phone · 390:** every screen in auto layout, in sections (Browse, Booking, Account, Artist area, Admin). A screen can be made wider or narrower and its content reflows; text uses the text styles and colours use the variables. Dialogs and staff panels are separate screen-sized frames that open as overlays.
- **Prototype:** press Play on a page. Desktop starts at Customer site, Artist area or Admin; tablet and phone at Customer site or Artist area. Links, the menu button, booking steps, sign-in, dialogs and the calendar panels all work. In the prototype's options, *Fit width* makes the screens fill the window. The three artist pages all open Kai's page, which stands in for all of them.

## The website (phase 4)

The customer pages in `client/` are the design pages turned into React: `client/src/styles/night-ink.css` is the design's CSS as it is, and `site.css` adds what static pages didn't need (pictures, loading and error states, real checkboxes and file inputs, the photo viewer, the animations). Every page was compared with its design page at 1440, 834 and 390px by measuring the position and size of each block, and the differences were fixed; what is left differs only where the sample data differs (more or fewer designs, reviews or free times).

Fixes found that way:

- The body line height: see *Type*.
- The design pages each carried only their own CSS, but the website has one stylesheet, so the flash gallery's card rules also reached the home page's cards (title row spacing and heading size). `site.css` gives the home cards their own values back.
- Sign in and Create an account use the design's centred form, full-width button and tick-box password rules.
- The flash gallery's consultation band goes between whole rows (after two of four rows on desktop), so no row is left half empty.

Deliberate differences from the drawings:

- *My account* has an *Edit details* button, as drawn, which needed a new server endpoint (`PUT /api/account`). The delete-account note says bookings still work with their code, because deleting an account keeps the bookings and their photos (the drawing said the references are deleted).
- Deleting an account asks for the password (the server requires it). So does changing the email in *Edit details*: a *Your password* field appears as soon as the email differs, because the email is the sign-in. The review dialog says the first name is shown with the review.
- *Cancel this booking?* starts with the focus on *Keep booking*, so a stray Enter doesn't cancel.
- The credits page lists the images the site really uses.

Changes after the design review (a critique of the built site at 1440, 1366 and 375px; all in `site.css` and the components, the design's own CSS is untouched):

- **Book goes straight to the time step.** *Book* on a flash design opens `/book/time?flash=<id>`, and *Plan a custom piece with Kai* opens `/book/time?type=consultation&artist=<id>`. The drawings sent both through *Choose what to book* first, where the choice was already made. Step 1 in the step bar still leads there to change it.
- **The Choose step has its own design list.** The header's *Book* button used to end at "pick a design on the flash sheet". The flash slip now lists the bookable designs (name, artist, size, time, price) to pick from; the flash sheet is linked for a larger look.
- **"Your booking" summary on the Time and Details steps:** a paper slip that stays in view on the right at 1024px and wider (design, artist, size, length, day and time, price, deposit, what is left to pay in the studio), and one line above the step on tablets and phones. It replaces the single line of text the Details step had.
- **Task pages have a compact header:** the booking steps, Manage a booking, My account, Sign in and Create an account drop the painting and the brush stroke and use a smaller title, so the task starts about 170px from the top instead of about 330px.
- **The day strip has arrows** at both ends on tablets and desktop and fades where more days wait. Phones swipe.
- **Flash drawings sit on the paper:** they are multiplied onto the frame's cream, so a drawing on white shows no white box, and a picture of any shape is scaled down whole inside its square frame.
- **Empty picture frames carry the studio's seal, faintly,** and flash frames say "Drawing coming soon", until real drawings are uploaded. An artist without photos shows one line under *Work*, not six empty tiles.
- **Home page:** the headline says what the studio does ("Japanese tattooing in Sofia"; the name is in the logo and the footer). The order is flash, artists, reviews, the custom-piece block, questions, contact (the motifs moved to the Flash page; see below). *What clients say* is new: the average and the three latest reviews on paper slips. Reviews show their rating as five stars, here and on the artist pages (red everywhere: the studio red on paper, a lighter red on black so it stays readable; an average such as 4.7 fills part of the last star).
- **No banner strips: a scroll hangs beside the title instead.** The drawn 150px strip cropped each painting to a thin slice and faded it into black, which read as a stock web header, and the brush stroke under each title looked machine-drawn. Aftercare and Not found now hang a simple wall scroll to the right of the title: a thin dark rod at the top and bottom, one string up to the nail, and a beige canvas with a flat picture drawn for the site, a red sun and an ink silhouette (a five-storey pagoda on Not found; Aftercare first had a stone lantern and now hangs the studio scroll, see below). It sways once and settles as the page opens (not with reduced motion). On phones the scroll is small and the text wraps around it. The artists' pages and Credits have no title scroll, no page has the brush stroke under its title, and the booking confirmation drops its strip so the seal stamp leads.
- **The studio scroll on Aftercare.** The studio's own wall scroll hangs beside the Aftercare title: the red BB seal where the other pictures have their sun, "Blade & Brush" in ink under it, a fine rule and "Sofia". For a while it also hung on the home page and on Flash; the second critique below took it off those.
- **Flash shows a tattoo machine instead of a scroll.** Beside the title, a coil tattoo machine drawn in cream line like the flash drawings (brass coil wire, a brass needle), held at a slant, its needle finishing a short red wave line. The line draws itself once as the page opens and the ink drop at the tip appears after it (both simply there with reduced motion). On phones it is smaller and the text wraps around it.
- **The artists' scrolls are the same wall scroll,** replacing the drawn wooden rods and grey-edged paper: the artist's name, signature piece and seal on the same beige canvas. Every part is sized from the scroll's width, so the small home-page scrolls, the Artists page and the artist's own page match. Pointing at or focusing an artist's link sways the scroll a little and underlines the name (with reduced motion, only the underline).
- **One line style for every drawing.** The site's own drawings (the scroll pictures and the tattoo machine) use three fixed line weights, as flash is drawn: a 2px outline, 1.3px inner lines and 0.8px detail (1.4, 1 and 0.6px on phones, where the drawings are small). The scroll pictures (the Not found pagoda, and the lantern drawn for Aftercare and no longer used) are ink line drawings over a flat red sun, the way flash is coloured, instead of black silhouettes. The roughened brush stroke between sections is now a plain hairline, the Aftercare timeline marks each day with a small ring instead of a paint dab, and the phone menu shows the tattoo machine instead of a strip of painting. The night painting in the home hero is the only painting left.
- **What the motifs mean moved to the Flash page,** under the sheet, where it helps someone choose a design: all eight in a four-column grid on desktop, every one shown on phones too (the end of the page, so no *Show all* button). The home page is about 1,350px shorter on desktop.
- **A slimmer footer:** a hairline, then the seal with the name at its normal size and the studio's line, *Visit* (address, an *Open in Maps* link, hours), *Contact* (tap-to-call phone, *Write to the studio*) and *Bookings*. The painting above it and the very large name are gone; the faint wave pattern at the bottom stays.
- **The header stays at the top while scrolling,** so *Book* and the menu are always in reach; on tablets and phones the menu opens over the page under it, wherever the visitor has scrolled to. Jump links (such as *Write to the studio*) stop below it.
- **Privacy policy and booking terms** (`/privacy`, `/terms`): plain reading pages in one column, linked from the footer's last row (with *Image credits*), from the booking form's consent section and from *Create an account*. What they say is what the server does: booking details erased 180 days after the appointment, messages deleted after 90 days, no cookies; the €30 deposit paid within 15 minutes, refunded when cancelled at least 48 hours ahead.
- **Each public page has its own description** for search results and link previews (Flash, Artists, each artist, Aftercare, Manage, the policies, Credits), and a shared link shows a preview picture (`og-image.jpg`: the night torii with the seal, 1200 × 630). Phones that save the site to the home screen get the seal on black (`apple-touch-icon.png`).
- **Brass pins instead of tape on the flash sheet.** The drawn grey washi tape had roughened edges that read as grey blobs; two small brass pins now hold the sheet at its top corners.
- **Smaller things:** flash cards in a row end level whatever the name's length; "pick one" marks are round (tick boxes stay square); artist seals are outlined on paper everywhere (the home sheet's were filled); Aftercare on desktop keeps "Something doesn't look right?" in view beside the days; footer links and stand-alone text links are 44px tall on phones.

**Animations** (both described in the first brief, not drawn):

- **Katana cut:** the first time in a browser session someone presses one of the two buttons in the home page hero, a sword stroke cuts the painting from the top-right to the bottom-left corner, the halves slide apart, twelve petals fall, and the next page opens after 0.7 seconds. After that the buttons go straight there, and so do Ctrl/Cmd-clicks and middle clicks. With reduced motion it is a 0.2 second fade.
- **Seal stamp:** on *You're booked* the studio seal stamps down onto the page and a little ink spreads around it. With reduced motion it is simply there.

**Sample data:** `npm run dev:mock` runs the website on sample data in the browser, so every page and flow can be tried without the server (see the README).

## The artist and admin area (phase 5)

The staff pages follow the staff designs: `client/src/styles/staff.css` is the design's staff CSS as it is (the same block in every staff page), and the pages are built from the drawn markup. Checked in sample-data mode at 1440, 834 and 390px, with no sideways scrolling at any width.

Built beyond the drawings, because the server can do it and staff need it:

- **Calendar:** Day and Week views work, with *Today* to jump back; a week shows the days the artist works plus any day with bookings. Blocks say when they need attention (waiting for a deposit, deposit overdue, over and waiting for Done or No-show). The details panel has the customer's phone and email as links, the idea and reference photos (opening in the photo viewer), and the actions: Done, No-show, Cancel, and *Reserve a session* from a consultation, which opens Reserve time with the customer already chosen.
- **Reserve time:** the customer search shows matching people from the artist's consultations and sessions as they type; times are on the 30-minute grid; overlaps are refused with the server's message.
- **My hours:** a day off can also be a day with different hours, with a note. After saving, bookings that now fall outside the hours are listed (they stay booked).
- **My flash and work:** an edit dialog for each design (with its picture and a delete that is refused while it is held or booked), captions for uploaded photos, and a *Signature piece* section for the picture on the artist's scroll.
- **Bookings (admin):** a status filter and a search next to the drawn filters, this week's numbers above the list, paging, and the same details panel with the admin's extra actions (cash deposit, editing the customer's details and the studio's notes, deleting for good).
- **Artists, Reviews, Messages, Users:** edit dialogs, logins, deleting with a confirmation, a filter for reviews waiting for a decision and messages still waiting, *Reply by email* or *Call* on each message, and *Add user* for new staff and customer logins.

Deliberate differences from the drawings:

- **Tablets use the phone's top bar** (the seal, the name, sign out, and the pages as scrolling tabs). The drawn tablet layout stacks the whole sidebar above the page, which put about 500px of navigation before any content.
- **Weekly hours keep one line per day on tablets** (two on phones). The drawing stacks the day-off box and both times under each day below 1024px, which made the week about three screens tall.
- **An artist's login shows the artist's name** in the top bar (Kai, not the username kai).
- **Reset password** sets a new password that the admin passes on, as the server does; the drawing's "Password reset sent" note implied an email the server doesn't send.
- Every confirmation that loses something starts with the safe choice focused, like the customer site.
- **The signature piece can be removed** (*Remove picture* under it, with a confirmation); the drawing only had *Replace picture*. The scroll then shows the studio seal again.

## Second design critique (November 2026)

- **A shorter home page:** hero, flash (one row of four), Recent work (four photos on phones), the artists as compact cards (signature piece, name, style, first line of the bio), reviews, a slim custom-piece banner and the contact form. Desktop went from 7,280 to about 5,500px, phones from 8,850 to about 6,600px. *Before your first tattoo* moved to the Aftercare page (the home page links to it).
- **The Artists page** gives each artist the first line of their bio, their hourly rate, *Book with …* (their flash) and *See …'s work*. An artist's own page drops the seal from its big scroll (the title already names them), and on phones shows About, the rates and the Book buttons before the scroll.
- **Lighter images:** every picture that ships with the site has a small WebP copy for lists and cards (`images/artists/small`, `images/work/small`, `images/flash/small`; given out as the image's `thumbUrl` by `DataSeeder`), and the hero is a WebP (212 KB instead of 359 KB). The phone home page went from about 2.5 MB of images to about 1 MB. `hero-portrait.jpg` and `banner-sky.jpg` are gone; `hero-landscape.jpg` stays only because the design's CSS still names it.
- **The studio scroll only on Aftercare:** the home page and Flash dropped it (Flash has the tattoo machine again); Aftercare kept it in place of the lantern, which reads better beside a care guide.
- **Smaller fixes:** nine sample reviews of two or three sentences (three per artist), booking opens on the first day with three or more free times, an artist's four photos fill one row, headings never leave one word alone, "colours", the footer's Instagram link on one line, a full tap height for the notice's link, and the admin's date filter typed as dd.mm.yyyy.

## Final design check (December 2026)

Every page measured at 1440, 834 and 390px (sideways overflow, text size, tap size, contrast, alt text, heading order), then looked over:

- **Flash sheets fit their designs:** with fewer designs than a full row (an artist with two, or a narrow filter) the sheet is only as wide as its cards instead of a mostly empty board. Phones keep one card per row.
- **An artist's page:** About and Rates start level with the top of the scroll, and the text runs a little wider.
- **My calendar on phones:** a day without bookings is one short row (the week went from about 1,800 to 1,400px). A day the artist doesn't work but has a reserved session on says "Closed to online booking" instead of "Closed".
- **Booked flash designs:** the switch says "Back on the sheet if cancelled" while a design is held or booked (that is what it decides then), and a tattooed design has no switch.
- **Phones:** My account's section menu ends with a fade instead of touching the screen's edge; the status stamps stay inside their cards; nothing is under 14px; the staff text buttons (Edit, Remove, Call...) and the staff area's logo are at least 44px; the booking choice and the admin's flash list have the missing level-2 heading (hidden, for screen readers). "Write to the studio" has a little space before its "First tattoo?" line.

## Sample content and what's left

- **Live:** the site runs on Render at https://tattoo-studio-it2n.onrender.com (see the README for how it is set up).
- **Payments:** deposits go through the server's own test payment page (a button confirms, no money moves). Revolut's sandbox needs a verified business, so a real provider is left for later; Stripe's test mode would plug in at `payment/PaymentProvider.java`.
- **Concept notice:** every page's footer says, under its closing line and across the full width, that Blade & Brush is a concept project, not a real studio (made-up details, no real bookings or payments, tattoo photos from Pinterest by other artists, AI-generated scroll pictures), the booking steps' footer says bookings and payments are not real, and the Image credits page has an *About this project* section listing every kind of asset, including the fonts and icons.
- **Made-up studio details:** Blade & Brush is a concept studio, so its address (14 Mastilo Street, Sofia), phone (+359 88 123 4567) and Instagram handles are invented: the studio's `bladeandbrush.sofia` in `client/src/lib/format.ts`, and the artists' `<name>.bladeandbrush`, given to the sample artists once per database by `DataSeeder`. The handles end in an unusual suffix so they are unlikely to be anyone's real account, but they are not checked against Instagram: replace them with real ones, or empty them, before the site is public. The hours (Tuesday to Sunday, 11:00 to 20:00) are the artists' bookable hours; databases seeded with the first 23:00 closing move to 20:00 once (`DataSeeder.STUDIO_HOURS_MARKER`), keeping any hours an artist changed.
- **Flash drawings:** all twelve sample designs have a drawing that ships with the website (`client/public/images/flash`, given to the designs once per database by `DataSeeder`; a picture an artist uploads is never replaced). To change one, replace the file under the same name (nothing else needed), or give it a new name in `DataSeeder.FLASH_PICTURES` and raise `FLASH_PICTURES_MARKER` by one: designs still showing a bundled drawing then get the new one, and pictures the artists uploaded stay. An artist can also upload a new picture in the staff area.
- **Picture rights:** the night painting, the sample flash drawings and the tattoo photos were found online and their makers are not known; the credits page says so and asks anyone who made one to write through the contact form to have it credited or taken down.
- **Signature pieces:** Kai's scroll shows a colour dragon, Dario's a horned demon mask and Nika's a crane, AI-generated for the site and shipped in `client/public/images/artists` (given to the sample artists once per database by `DataSeeder.SIGNATURE_PICTURES`; raise `SIGNATURE_PICTURES_MARKER` when one changes; an upload is never replaced). The scroll crops a piece to fill its tall frame, and `PIECE_FOCUS` in `Studio.tsx` keeps each shipped creature's head in view. **Artist work:** the home page's *Recent work* shows the eight newest portfolio photos, linking to their artists, with an "Example work" note (it stays hidden when there are none). Thirteen sample photos, collected from Pinterest for this concept project and credited as such, ship in `client/public/images/work` (cropped to leave out a face and a waistband) and are added to the artists once per database by `DataSeeder.SAMPLE_WORKS`; sample mode shows the same ones. Every upload needs a caption, which is the photo's description for screen readers. Before the site is public, replace them with the studio's own photos.
- **Figma matches the website:** every screen was rebuilt from the finished site in November 2026 (33 desktop, 26 tablet, 26 phone, including the privacy policy and booking terms), with the site's own pictures and the prototype links wired again. The tablet and phone pages have no *Working hours*, *Flash and work* or admin screens, as before.
- Every staff page has been tried against the real server: the admin pages, and the artist pages (calendar and Reserve time, hours and days off with the conflicts note, flash designs with pictures, portfolio photos).
- In Figma the header and footer are frames in each screen, not components, and the faint wave pattern behind the footer is left out.
