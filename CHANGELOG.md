# Changelog

All notable changes to this project will be documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.1.0/),
and this project adheres to [Calendar Versioning](https://calver.org/) of
the following form: YYYY.0M.0D.

## 2026.11.07

### Added

- Designed a proof of concept for WorkoutLog component

### Updated

- Changed design to make `repsFor` a secondary method and add an
  `anyExercise` kernel method so secondary methods can loop through the log


## 2026.11.08

### Added

- Designed a WorkoutLog component
- Designed a PersonalRecordTracker component
- Designed a WorkoutRoutine component


## 2026.11.09

### Added

- Designed kernel and enhanced interfaces for WorkoutLog component
- Added a component hierarchy diagram


## 2026.11.10

### Added

- Designed abstract class for WorkoutLog component
- Implemented toString, equals, and hashCode using only kernel methods


## 2026.11.11

### Added

- Designed kernel implementation for WorkoutLog component using a Map representation (WorkoutLog1L)


## 2026.11.13

### Added

Designed test suite for WorkoutLog component
Designed two different use cases for WorkoutLog component
Completed the portfolio project reflection

## 2026.12.06

### Added
- Simplified the contracts in `WorkoutLogKernel.java` and `WorkoutLog.java`
- Cleaned up the documentation in `WorkoutLog1L.java` and
  `WorkoutLogSecondary.java`


## 2026.12.09

### Addded
- Restructured `WorkoutLog1LTest.java` and `WorkoutLogTest.java` to use
  createFromArgs with a test and reference log and systematic 0, 1, many cases
- Fixed Checkstyle warnings in `RepGoalTracker.java`,
  `WeeklyWorkoutSummary.java`, and `WorkoutLogProof.java`
- Polished the use cases and proof of concept
- Updated the Part 6 reflection

### Important Side Note

- I'm not that used to the commit and push workflowing, so I tended to finish a big chunk of work on my end and then push it all at once,so most of my changes and commits will likely be shown to be done in single days.