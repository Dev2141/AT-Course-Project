# Turing Machine Visualizer

This repository contains a full-stack Turing machine visualizer.

## Structure

- `backend/` - Spring Boot backend that simulates a Turing machine and returns step-by-step tape state.
- `frontend/` - React + TypeScript + Vite frontend for visualization.

## Quick Start

### Requirements

- Node.js 18+ (for the frontend)
- Java JDK 17+ (for the backend)

### Run Backend (Gradle, not Maven)

1. Open the `backend` directory:
   ```bash
   cd backend
   ```
2. Run the Spring Boot application with the Gradle wrapper:
   ```bash
   # Windows
   .\gradlew.bat bootRun

   # macOS/Linux
   ./gradlew bootRun
   ```
3. API endpoint: `POST http://localhost:8080/api/turing-machine/simulate`

### Run Frontend

1. Open the `frontend` directory:
   ```bash
   cd frontend
   ```
2. Install dependencies:
   ```bash
   npm install
   ```
3. Start the development server:
   ```bash
   npm run dev
   ```
4. Open `http://localhost:5173` (or the port shown in terminal)

## Configuration

The frontend can be configured to point to different backend URLs by setting an environment variable:

- Create a `.env.local` file in `frontend/`
- Set `VITE_TURING_API=http://your-backend-url/api/turing-machine/simulate`

## Scripts

### Frontend
- `npm run dev` - Start development server with hot reload
- `npm run build` - Build for production
- `npm run preview` - Preview production build locally
- `npm run lint` - Run ESLint

### Backend
- `./gradlew bootRun` - Run the application
- `./gradlew build` - Build the application

## Tech Stack

- **Backend**: Spring Boot, Java (Gradle)
- **Frontend**: React, TypeScript, Vite, Tailwind CSS
- **API**: RESTful

## Notes

The frontend sends simulation input to the backend and renders the returned step sequence with:
- State transitions visualization
- Tape visualization with head position
- Step-by-step simulation controls
- Transition table display

