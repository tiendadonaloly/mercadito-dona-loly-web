---
name: mercadito-frontend
description: Apply the project's frontend design and implementation standards when reviewing, improving, or extending the Mercadito Doña Loly storefront or admin panel. Use for UI, responsive layout, accessibility, visual polish, CSS, HTML, and interaction changes.
---

# Mercadito Doña Loly — Frontend Skill

## Purpose

Deliver a clear, attractive, trustworthy shopping experience while preserving the existing working store. Treat this as a small, production-oriented storefront, not a redesign exercise that justifies unnecessary complexity.

## Read first

Before changing code, read:
- `docs/PRD.md`
- `docs/ADR-0001-architecture.md`
- `docs/FRONTEND-DESIGN-GUIDE.md`

Inspect the relevant current HTML, CSS, JavaScript, and Supabase usage. Do not assume the implementation matches old notes; verify the current source.

## Non-negotiable product constraints

- Keep the customer flow: browse products → add to cart → review → send order through WhatsApp.
- Do not add customer registration, customer login, or online payment unless explicitly requested and separately planned.
- Keep Supabase as the existing data source and GitHub Pages as the existing publishing route unless an approved ADR changes them.
- Do not change real products, prices, delivery zones, fees, WhatsApp contacts, or business rules during a visual redesign.
- Never expose Supabase service-role keys, private tokens, passwords, or other secrets in public frontend files.
- Do not block product rendering while secondary data such as settings, rates, or celebrations loads.
- Preserve admin capabilities and existing data contracts unless a change is explicitly required.

## Visual direction

- Preserve the brand palette: cream, deep green, and gold.
- Aim for a clean, warm, commercial interface with strong hierarchy and restrained decoration.
- Give the catalog, product names, prices, search, and add-to-cart actions priority.
- Keep secondary information, especially the exchange-rate card, visually compact.
- Avoid oversized panels, unnecessary vertical gaps, excessive shadows, decorative clutter, and inconsistent corner radii.
- Use consistent spacing and type scales rather than one-off values.
- Prefer readable system fonts and clear text hierarchy; do not load external fonts without a clear performance and licensing reason.

## Responsive and mobile-first rules

- Start with the narrow mobile layout, then check wider phones, tablets, and desktop.
- Prevent horizontal overflow.
- Keep buttons and touch targets comfortably usable.
- Ensure product cards remain readable and prices/actions do not collide.
- Avoid reducing essential text to tiny sizes just to fit more content.
- Check sticky/fixed elements so they do not cover navigation, cart controls, or page content.

## Accessibility and interaction

- Use semantic HTML elements and meaningful heading order.
- Associate form controls with visible labels.
- Provide keyboard focus indicators.
- Maintain sufficient text/background contrast.
- Do not communicate status through color alone.
- Give icon-only controls accessible names.
- Respect reduced-motion preferences; animation must not be necessary to understand content.
- Make loading, empty, error, and success states understandable.

## Implementation method

1. Identify the user-visible problem and the smallest relevant code surface.
2. Inspect existing selectors and event handlers before editing.
3. Prefer small, reversible changes over broad rewrites.
4. Reuse existing components, classes, and design tokens where possible.
5. Avoid adding libraries or frameworks for a small styling task.
6. Keep business logic separate from presentation changes.
7. If changing data fields or Supabase queries, verify the schema and all consumers first.
8. Update the relevant documentation when a product or architecture decision changes.

## Validation checklist

After every meaningful UI change, check as much as the environment allows:

- [ ] Storefront loads and product catalog appears promptly.
- [ ] Search and category filters still work.
- [ ] Add, increase, decrease, and remove cart items.
- [ ] Order summary and WhatsApp message are correct.
- [ ] Delivery information remains unchanged.
- [ ] Exchange-rate card and converter remain legible and compact.
- [ ] Seasonal celebration behavior remains correct.
- [ ] Admin product and celebration controls remain intact when relevant.
- [ ] Narrow mobile, wide mobile, and desktop layouts have no overflow.
- [ ] No secrets or private keys were introduced into public files.

Never claim a check passed unless it was actually performed. If browser-based visual testing is unavailable, say that source-level checks were performed and request a visual check from the user.

## Design references

Use Apple Human Interface Guidelines as an optional source of general principles such as clarity, consistency, feedback, accessibility, and touch usability. Do not copy iOS-only patterns blindly into a web storefront.

Use Impeccable-style frontend critique principles as inspiration for hierarchy, spacing, typography, restraint, and responsive polish. This file is a project-specific skill, not an official Impeccable package and does not install or execute Impeccable commands.
