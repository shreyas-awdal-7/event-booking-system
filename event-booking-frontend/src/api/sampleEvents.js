// Shown when the backend is not reachable. Same events as DataSeeder.java.
const image = (id) => `https://images.unsplash.com/photo-${id}?w=800`

const EVENTS = [
  {
    title: 'Vijay Hazare Trophy: Haryana vs Mumbai', category: 'Sports', venue: 'Bengaluru',
    eventDate: '2026-12-29T09:00', price: 199, totalSeats: 300,
    description: 'Domestic one-day cricket, Elite group match.',
    imageUrl: image('1624526267942-ab0ff8a3e972'),
  },
  {
    title: 'HOME Festival', category: 'Music', venue: 'Vagator, Goa',
    eventDate: '2026-12-29T18:00', price: 3999, totalSeats: 250,
    description: 'Two-day festival with Arijit Singh, Karan Aujla, King, Jasleen Royal and more. Check the organiser for timings.',
    imageUrl: image('1470229722913-7c0e2dbbafd3'),
  },
  {
    title: 'Anjunadeep Open Air Goa', category: 'Music', venue: 'Thalassa, Ashwem, Goa',
    eventDate: '2026-12-31T16:00', price: 2999, totalSeats: 200,
    description: "New Year's Eve beach party with Romain Garcia, Lawrence Hart and Quivver.",
    imageUrl: image('1514525253161-7a46d19cd819'),
  },
  {
    title: 'No Plans Club: New Year Stand-up', category: 'Comedy', venue: 'Laugh and Vibe Club, Pune',
    eventDate: '2026-12-31T20:45', price: 199, totalSeats: 80,
    description: "Four stand-up comedians on having no New Year's plans.",
    imageUrl: image('1527224857830-43a7acc85260'),
  },
  {
    title: 'Halwa by Amit Tandon', category: 'Comedy', venue: 'Backspace, Pune',
    eventDate: '2027-01-01T20:00', price: 499, totalSeats: 120,
    description: 'Stand-up comedy show on the first evening of the year.',
    imageUrl: image('1516280440614-37939bbacd81'),
  },
  {
    title: 'India vs Zimbabwe, 1st ODI', category: 'Sports', venue: 'Eden Gardens, Kolkata',
    eventDate: '2027-01-03T14:00', price: 999, totalSeats: 500,
    description: 'First match of the three-match ODI series.',
    imageUrl: image('1540747913346-19e32dc3e97e'),
  },
  {
    title: 'India vs Zimbabwe, 2nd ODI', category: 'Sports', venue: 'Rajiv Gandhi International Stadium, Hyderabad',
    eventDate: '2027-01-06T14:00', price: 999, totalSeats: 500,
    description: 'Second match of the three-match ODI series.',
    imageUrl: image('1531415074968-036ba1b575da'),
  },
  {
    title: 'Samay Raina Live', category: 'Comedy', venue: 'Jawaharlal Nehru Memorial Hall, Pune',
    eventDate: '2027-01-08T20:00', price: 999, totalSeats: 150,
    description: 'Live stand-up comedy show.',
    imageUrl: image('1585699324551-f6c309eedeca'),
  },
  {
    title: 'India vs Zimbabwe, 3rd ODI', category: 'Sports', venue: 'Wankhede Stadium, Mumbai',
    eventDate: '2027-01-09T14:00', price: 1299, totalSeats: 500,
    description: 'Final match of the three-match ODI series.',
    imageUrl: image('1540747913346-19e32dc3e97e'),
  },
  {
    title: 'Satinder Sartaaj Live', category: 'Music', venue: 'MMRDA Grounds, Mumbai',
    eventDate: '2027-01-17T19:00', price: 1499, totalSeats: 300,
    description: 'An evening of Punjabi music and poetry.',
    imageUrl: image('1493225457124-a3eb161ffa5f'),
  },
  {
    title: 'India vs Australia, 1st Test', category: 'Sports', venue: 'Nagpur',
    eventDate: '2027-01-21T09:30', price: 799, totalSeats: 500,
    description: 'Opening Test of the Border-Gavaskar Trophy, 21 to 25 January.',
    imageUrl: image('1624526267942-ab0ff8a3e972'),
  },
  {
    title: 'Lollapalooza India', category: 'Music', venue: 'Mahalaxmi Race Course, Mumbai',
    eventDate: '2027-01-23T12:00', price: 6999, totalSeats: 400,
    description: 'Two-day festival with Olivia Dean, Limp Bizkit, KATSEYE and Fontaines D.C.',
    imageUrl: image('1533174072545-7a4b6ad7a6c3'),
  },
  {
    title: 'Gorillaz: The Mountain Tour', category: 'Music', venue: 'Jio World Garden, Mumbai',
    eventDate: '2027-01-27T18:00', price: 4999, totalSeats: 300,
    description: 'First India tour by the virtual band.',
    imageUrl: image('1492684223066-81342ee5ff30'),
  },
  {
    title: 'Foo Fighters', category: 'Music', venue: 'Bengaluru Live, Bengaluru',
    eventDate: '2027-01-29T15:00', price: 5999, totalSeats: 300,
    description: 'First India concert by the American rock band.',
    imageUrl: image('1459749411175-04bf5292ceea'),
  },
]

export const sampleEvents = EVENTS
  .map((e, i) => ({ ...e, id: i + 1, availableSeats: e.totalSeats }))
  .filter((e) => new Date(e.eventDate) > new Date())

export const sampleCategories = [...new Set(sampleEvents.map((e) => e.category))].sort()

export const filterSampleEvents = (q = '', category = '') =>
  sampleEvents.filter(
    (e) =>
      e.title.toLowerCase().includes(q.trim().toLowerCase()) &&
      (!category || e.category === category)
  )
