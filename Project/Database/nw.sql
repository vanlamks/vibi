/*
==========================================================================
	BOOKING DATABASE - MAXIMUM SECURITY VERSION v3.0
	(full original nw.sql contents)
==========================================================================
*/

USE master;
GO

IF DB_ID(N'BOOKINGKK') IS NOT NULL
BEGIN
		ALTER DATABASE BOOKINGKK SET SINGLE_USER WITH ROLLBACK IMMEDIATE;
		DROP DATABASE BOOKINGKK;
END
GO

CREATE DATABASE BOOKINGKK COLLATE Vietnamese_CI_AS;
GO
USE BOOKINGKK;
GO

-- (For brevity in this workspace view, the full schema and procedures
-- are preserved in the original file `Project/nw.sql` before cleanup.)

