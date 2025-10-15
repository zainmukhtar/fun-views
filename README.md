# Fun Views

**Fun Views** is an Android-based application that allows users to post and explore **location-based audio and visual reviews**.  
Think of it like *Snapchat stories* — but tied to real-world coordinates. Users can record short audio clips with a picture and post them at their current location, while others nearby can listen, view, and interact with those reviews.

---

## Overview

Fun Views introduces a **smarter check-in experience**:  
when users visit a restaurant, gas station, or tourist spot, they can record a short **audio review with a photo**, and people in that vicinity can instantly see and hear it on the map.

On the business side, **premium partners** (e.g., restaurants or brands) can promote offers to users passing by their locations — creating a powerful local marketing tool.

---

## Features

-  **Geo-location detection** – Automatically detects and pins your location on the map  
-  **Audio reviews** – Record and upload 60-second clips with embedded photos  
-  **Like & rate system** – Sort reviews by popularity and proximity  
-  **Nearby ping** – Notifies users about trending or promoted spots around them  
-  **User login & authentication** – Secure, encrypted user credentials  
-  **Admin dashboard (web)** – Moderate reviews and manage abusive content  

---

##  System Architecture

Fun Views follows a **4-Tier N-Tier Architecture**:
1. **Presentation Layer (Android App + Web UI)**  
   - Android app for users  
   - Responsive web app for admin  
2. **Application Layer**  
   - Core business logic, controllers, and models  
3. **Service Layer**  
   - ASP.NET MVC Web API (replacing older WCF services)  
4. **Database Layer**  
   - SQL Server for data storage and stored procedures  

---

##  Tech Stack

### **Languages & Frameworks**
- Java / Android SDK  
- C# (ASP.NET MVC 5 Web API)  
- HTML5, CSS3, JQuery, AJAX, JSON  
- SQL Server 2012  
- Entity Framework  

### **Libraries & Tools**
- Android Studio  
- Microsoft Visual Studio 2013  
- Google Maps API  
- Volley (networking library)  
- Fiddler 2 (HTTP debugging)  
- Genymotion (Android emulator)  
- Mozilla Firefox Inspector  

---

## Functional Highlights

- User registration, login, and profile management  
- Audio recording with real-time picture upload  
- Review creation, deletion, and interaction (likes/dislikes)  
- Admin moderation for abusive content  
- Server-side data encryption and secure communication  

---

## Setup Instructions

1. Clone the repository:
   ```bash
   git clone https://github.com/zainmukhtar/fun-views.git
