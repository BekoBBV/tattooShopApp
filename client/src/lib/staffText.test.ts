import { describe, expect, it } from "vitest"
import { mailtoHref, shorten } from "./staffText"

describe("shorten", () => {
  it("keeps short text as it is", () => {
    expect(shorten("Koi on the forearm", 60)).toBe("Koi on the forearm")
  })

  it("cuts long text at a word break and marks the cut", () => {
    const idea = "Test consultation for checking the artist pages; will be cancelled"
    const short = shorten(idea, 60)
    expect(short).toBe("Test consultation for checking the artist pages; will be…")
    expect(short.length).toBeLessThanOrEqual(60)
  })

  it("cuts one very long word where it must", () => {
    expect(shorten("x".repeat(80), 10)).toBe(`${"x".repeat(9)}…`)
  })
})

describe("mailtoHref", () => {
  it("links a plain address as it is", () => {
    expect(mailtoHref(" mira@example.com ")).toBe("mailto:mira@example.com")
  })

  it("keeps typed extras inside the address instead of adding fields to the email", () => {
    expect(mailtoHref("a@b.com?cc=x@y.com&body=Hi")).toBe("mailto:a@b.com%3Fcc%3Dx@y.com%26body%3DHi")
  })
})
