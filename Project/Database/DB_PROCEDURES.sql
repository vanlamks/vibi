-- DB_PROCEDURES.sql
-- Mẫu stored procedures an toàn cho SQL Server (T-SQL)
-- Lưu ý: không dùng dynamic SQL; validate inputs ở tầng ứng dụng; cấp quyền execute cho account ứng dụng

SET ANSI_NULLS ON
GO
SET QUOTED_IDENTIFIER ON
GO

IF OBJECT_ID('dbo.usp_GetUsers', 'P') IS NOT NULL
    DROP PROCEDURE dbo.usp_GetUsers
GO
CREATE PROCEDURE dbo.usp_GetUsers
    @Search NVARCHAR(100) = NULL
AS
BEGIN
    SET NOCOUNT ON;
    SELECT Id, Username, CreatedAt
    FROM dbo.[Users]
    WHERE (@Search IS NULL) OR (Username LIKE '%' + @Search + '%');
END
GO

IF OBJECT_ID('dbo.usp_AddUser', 'P') IS NOT NULL
    DROP PROCEDURE dbo.usp_AddUser
GO
CREATE PROCEDURE dbo.usp_AddUser
    @Username NVARCHAR(50),
    @PasswordHash NVARCHAR(200)
AS
BEGIN
    SET NOCOUNT ON;
    INSERT INTO dbo.[Users] (Username, PasswordHash, CreatedAt)
    VALUES (@Username, @PasswordHash, SYSDATETIME());
    SELECT SCOPE_IDENTITY() AS NewId;
END
GO

IF OBJECT_ID('dbo.usp_UpdateUser', 'P') IS NOT NULL
    DROP PROCEDURE dbo.usp_UpdateUser
GO
CREATE PROCEDURE dbo.usp_UpdateUser
    @Id INT,
    @Username NVARCHAR(50)
AS
BEGIN
    SET NOCOUNT ON;
    UPDATE dbo.[Users]
    SET Username = @Username
    WHERE Id = @Id;
END
GO

IF OBJECT_ID('dbo.usp_DeleteUser', 'P') IS NOT NULL
    DROP PROCEDURE dbo.usp_DeleteUser
GO
CREATE PROCEDURE dbo.usp_DeleteUser
    @Id INT
AS
BEGIN
    SET NOCOUNT ON;
    DELETE FROM dbo.[Users]
    WHERE Id = @Id;
END
GO

-- Logging procedure
IF OBJECT_ID('dbo.usp_LogEvent', 'P') IS NOT NULL
    DROP PROCEDURE dbo.usp_LogEvent
GO
CREATE PROCEDURE dbo.usp_LogEvent
    @Level NVARCHAR(10),
    @Message NVARCHAR(MAX)
AS
BEGIN
    SET NOCOUNT ON;
    INSERT INTO dbo.[Logs] ([Level], [Message], CreatedAt)
    VALUES (@Level, @Message, SYSDATETIME());
END
GO
