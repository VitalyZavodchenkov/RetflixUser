CREATE TABLE UsersRoles
(
    userID INT REFERENCES Users(ID),
    roleID INT REFERENCES Roles(ID)
);