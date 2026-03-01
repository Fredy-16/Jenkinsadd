Feature: Flight ticket booking cheapair

Background:
  Given user is on CheapAir home page

Scenario: Book two way flight ticket booking
  When user books flight from "Chandigarh" to "Hyderabad"
  And selects depart and return dates
  Then available flights should be displayed
