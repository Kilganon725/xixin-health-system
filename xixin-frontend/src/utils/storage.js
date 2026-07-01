const BOOKING_DRAFT_KEY = 'xixin_booking_draft'

export function getBookingDraft() {
  try {
    const raw = sessionStorage.getItem(BOOKING_DRAFT_KEY)
    return raw ? JSON.parse(raw) : null
  } catch {
    sessionStorage.removeItem(BOOKING_DRAFT_KEY)
    return null
  }
}

export function setBookingDraft(draft) {
  sessionStorage.setItem(BOOKING_DRAFT_KEY, JSON.stringify(draft))
}

export function removeBookingDraft() {
  sessionStorage.removeItem(BOOKING_DRAFT_KEY)
}
