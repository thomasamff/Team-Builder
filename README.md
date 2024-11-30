# Team builder - My Term Project

## What will the application do?
The goal for my term project would be to make a team builder app. I want to create an interface that can create a person object that hold their stats (ie. their name, position, height, etc) and can create teams to house those people. It'll be used as a tool for organization.

## Who will use it?
It could be used by anyone interested in a sport/team setting:
- SRC Intramurals
- Sports teams
- Sport tournement hosts
- Internal jobs of a retail store

It does not even need to be in a sport environment, as long as it has the user intends to use it in a team setting.


## Why is this project of interest?
 I take a lot of interest in sports and the ongoing season of the NFL inspired me to make this project. 

 When I play on new sports teams, it always takes some time to become accustomed to my new teammates. This project can let me get a basic knowledge on a fellow teammate in my team, or let me see the stats of other players in different teams.


## User Stories
- As a user, I want to create a team and name it using a sequence of buttons
- As a user, I want to create a person, name them, and add them to a team using a sequence of buttons
- As a user, I want to see the teams that I have created using a sequence of buttons
- As a user, I want to see the players I have added to a team using a sequence of buttons
- As a user, I want to have a save button to make a file with all Teams and Players made
- As a user, I want to have a load button to load a previously saved state

## Instructions for User End
- Navigate to the Team Maker by clicking the start button on the home screen which is being pointed by the uploaded Image
- You can create a Team by clicking Team Options -> Create Team -> Enter team name in Typing bar -> Enter
- You can create a Player and add them to a Team by clicking Create a Player -> Enter team name in Typing bar -> Enter -> Enter team name to draft to + Draft to team button or Undrafted
- You can view Active teams by clicking Show Teams button
- You can view Players on a Team by clicking Team Options -> View Team Roster -> Enter team name in Typing bar -> Enter
- You can save your state by clicking Save State
- You can load a previously saved state by clicking Load State


## Reflection
If I were to have more time to work on this project, I would start by taking out any unnecessary coupling among the Player and Team classes. Because we learned about coupling later in the course, much of the code that I had created in Phase 2 had many methods that performed the same thing in each respective class. Another thing that I would do is clean up the code within the various methods created in the models package. At the beginning of this project, I had very little experience coding, resulting in very messy syntax and difficult to understand code. Going forward with the knowledge I have now, I can clean up some of the code by making it more concise or use helper methods to achieve the same concept, rather than get it done all in one method.