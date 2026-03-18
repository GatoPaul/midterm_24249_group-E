# 📮 Postman Presentation Guide - Community Support System

## 🚀 Quick Setup (Before Presentation)

### Step 1: Start Your Application
```bash
cd community-support-system
mvnw spring-boot:run
```
OR
```bash
java -jar target/community-support-system-0.0.1-SNAPSHOT.jar
```

**Verify it's running**: Open browser → `http://localhost:8081`

### Step 2: Import Postman Collection
1. Open Postman
2. Click **Import** button (top left)
3. Select file: `Community-Support-System-API.postman_collection.json`
4. Click **Import**

### Step 3: Verify Base URL
- All requests use: `http://localhost:8081`
- If your port is different, update in `application.properties`

---

## 🎯 PRESENTATION FLOW - Testing Each Requirement

### ✅ REQUIREMENT 1: ERD with 5+ Tables (3 Marks)

**What to Show**: 
- Open the ERD image: `ERD/Community Support System.png`
- Explain the 6 tables: users, locations, skills, requests, assignments, user_skills

**Postman Demo**:
```
1. GET http://localhost:8081/api/locations
   → Shows locations table data

2. GET http://localhost:8081/api/users
   → Shows users table data

3. GET http://localhost:8081/api/skills
   → Shows skills table data

4. GET http://localhost:8081/api/requests
   → Shows requests table data

5. GET http://localhost:8081/api/assignments
   → Shows assignments table data
```

---

### ✅ REQUIREMENT 2: Saving Location (2 Marks)

**What to Explain**: 
- Location entity with province, district, sector, cell, village
- Relationships handled with @OneToMany to users
- Data stored using JPA repository

**Postman Demo**:

**Test 1: Create New Location**
```http
POST http://localhost:8081/api/locations
Content-Type: application/json

{
  "province": "Southern Province",
  "district": "Huye",
  "sector": "Tumba",
  "cell": "Matyazo",
  "village": "Karama",
  "provinceCode": "SP"
}
```

**Expected Response**: 201 Created with location data including auto-generated `locationId`

**Test 2: Verify Location Saved**
```http
GET http://localhost:8081/api/locations
```

**Expected Response**: List includes the newly created location

**Test 3: Get Location by ID**
```http
GET http://localhost:8081/api/locations/1
```

---

### ✅ REQUIREMENT 3: Sorting & Pagination (5 Marks)

**What to Explain**:
- Using Pageable interface from Spring Data JPA
- PageRequest.of(page, size, Sort.by(field))
- Improves performance by loading data in chunks

**Postman Demo**:

**Test 1: Pagination - Page 0, Size 5**
```http
GET http://localhost:8081/api/locations/search?province=Kigali&page=0&size=5&sortBy=district
```

**Expected Response**:
```json
{
  "content": [...],
  "pageable": {
    "pageNumber": 0,
    "pageSize": 5
  },
  "totalPages": 2,
  "totalElements": 10,
  "last": false,
  "first": true
}
```

**Test 2: Pagination - Page 1 (Next Page)**
```http
GET http://localhost:8081/api/locations/search?province=Kigali&page=1&size=5&sortBy=district
```

**Test 3: Sorting by Different Fields**
```http
GET http://localhost:8081/api/locations/search?province=Kigali&sortBy=provinceCode
```

**Test 4: User Pagination with Sorting**
```http
GET http://localhost:8081/api/users/search?role=VOLUNTEER&province=Kigali&page=0&size=10&sortBy=name
```

**Test 5: Request Pagination**
```http
GET http://localhost:8081/api/requests?page=0&size=5
```

**What to Highlight**:
- `page`: Page number (0-indexed)
- `size`: Records per page
- `sortBy`: Field to sort by
- Response includes: totalPages, totalElements, first, last flags

---

### ✅ REQUIREMENT 4: Many-to-Many Relationship (3 Marks)

**What to Explain**:
- User ↔ Skill relationship
- Join table: `user_skills` with columns (user_id, skill_id)
- @ManyToMany annotation with @JoinTable

**Postman Demo**:

**Test 1: Get All Skills**
```http
GET http://localhost:8081/api/skills
```

**Test 2: Get User with Skills**
```http
GET http://localhost:8081/api/users/2
```

**Expected Response**: User object with `skills` array

**Test 3: Add Skill to User (Many-to-Many)**
```http
POST http://localhost:8081/api/users/2/skills/3
```

**Expected Response**: User object with updated skills list

**Test 4: Get User Skills**
```http
GET http://localhost:8081/api/users/2/skills
```

**Test 5: Remove Skill from User**
```http
DELETE http://localhost:8081/api/users/2/skills/3
```

**What to Highlight**:
- One user can have multiple skills
- One skill can belong to multiple users
- Join table manages the relationship
- No duplicate entries (composite primary key)

---

### ✅ REQUIREMENT 5: One-to-Many Relationship (2 Marks)

**What to Explain**:
- Location → User (One location has many users)
- User → Request (One user creates many requests)
- Request → Assignment (One request has many assignments)
- Foreign key in the "many" side

**Postman Demo**:

**Test 1: One Location → Many Users**
```http
GET http://localhost:8081/api/users/province/Kigali City
```

**Expected Response**: Multiple users from same location

**Test 2: One User → Many Requests**
```http
GET http://localhost:8081/api/requests
```

**Expected Response**: Shows requests with `requester` object (foreign key relationship)

**Test 3: Create Request (Establishes One-to-Many)**
```http
POST http://localhost:8081/api/requests
Content-Type: application/json

{
  "title": "Need plumbing help",
  "description": "Leaking pipe in kitchen",
  "category": "Plumbing",
  "requesterId": 1,
  "skillId": 1
}
```

**Test 4: Get User's Requests**
```http
GET http://localhost:8081/api/users/1
```

**Expected Response**: User object with `requests` array

**What to Highlight**:
- Foreign key: `location_id` in users table
- Foreign key: `requester_id` in requests table
- Foreign key: `request_id` in assignments table
- Cascade operations (delete user → delete requests)

---

### ✅ REQUIREMENT 6: One-to-One Relationship (2 Marks)

**What to Explain**:
- Current active assignment for a request (one request → one active assignment)
- Uses unique constraint on foreign key

**Postman Demo**:

**Test 1: Get Current Assignment for Request**
```http
GET http://localhost:8081/api/assignments
```

**Filter response to show**: One request has one active (not completed) assignment

**Test 2: Create Assignment (One-to-One for active)**
```http
POST http://localhost:8081/api/assignments
Content-Type: application/json

{
  "requestId": 1,
  "volunteerId": 2
}
```

**What to Highlight**:
- A request can have only ONE active assignment at a time
- Once completed, a new assignment can be created (history)
- Uses `completedAt IS NULL` to identify current assignment

---

### ✅ REQUIREMENT 7: existsBy() Method (2 Marks)

**What to Explain**:
- Spring Data JPA method naming convention
- Returns boolean (true/false)
- More efficient than findBy (doesn't load entity)
- Uses COUNT query in SQL

**Postman Demo**:

**Test 1: Check if Province Code Exists**
```http
GET http://localhost:8081/api/locations/exists/province-code/KGL
```

**Expected Response**: `true` (if exists) or `false`

**Test 2: Check if Email Exists**
```http
GET http://localhost:8081/api/users/exists/email/admin@admin.com
```

**Expected Response**: `true`

**Test 3: Check Non-Existent Email**
```http
GET http://localhost:8081/api/users/exists/email/notfound@example.com
```

**Expected Response**: `false`

**Test 4: Check if Phone Number Exists**
```http
GET http://localhost:8081/api/users/exists/phone/0781234567
```

**What to Highlight**:
- Used for validation before creating records
- Prevents duplicate entries
- Efficient (doesn't load full entity)
- SQL: `SELECT COUNT(*) > 0 FROM users WHERE email = ?`

---

### ✅ REQUIREMENT 8: Users by Province (4 Marks)

**What to Explain**:
- Two implementations: by province code AND by province name
- Uses JPQL with JOIN
- Custom @Query annotation

**Postman Demo**:

**Test 1: Get Users by Province Code**
```http
GET http://localhost:8081/api/users/province-code/KGL
```

**Expected Response**: All users in Kigali (using province code)

**Test 2: Get Users by Province Name**
```http
GET http://localhost:8081/api/users/province/Kigali City
```

**Expected Response**: All users in Kigali City (using province name)

**Test 3: Get Users by District**
```http
GET http://localhost:8081/api/users/district/Gasabo
```

**Test 4: Get Volunteers by Province**
```http
GET http://localhost:8081/api/users/volunteers/province/Kigali City
```

**Expected Response**: Only volunteers in Kigali City

**Test 5: Get Users by Province and District**
```http
GET http://localhost:8081/api/users/location/Kigali City/Gasabo
```

**What to Highlight**:
- JPQL Query: `SELECT u FROM User u WHERE u.location.provinceCode = :provinceCode`
- Joins users table with locations table
- Can filter by province code OR province name
- Can combine with role filtering (volunteers only)

---

## 🎬 PRESENTATION SEQUENCE (Recommended Order)

### 1. Introduction (1 minute)
- "I've built a Community Support System using Spring Boot"
- "It connects citizens who need help with volunteers who can help"
- "Let me demonstrate how it meets all requirements"

### 2. Show ERD (1 minute)
- Open `ERD/Community Support System.png`
- Point out 6 tables
- Explain relationships briefly

### 3. Start Postman Demo (8-10 minutes)

**Order of Testing**:

1. **Show All Data** (30 seconds)
   - GET /api/locations
   - GET /api/users
   - GET /api/skills

2. **Requirement 2: Save Location** (1 minute)
   - POST /api/locations (create new)
   - GET /api/locations (verify saved)

3. **Requirement 3: Pagination & Sorting** (2 minutes)
   - GET /api/locations/search?page=0&size=5&sortBy=district
   - GET /api/locations/search?page=1&size=5
   - Show response structure (totalPages, totalElements)

4. **Requirement 4: Many-to-Many** (1.5 minutes)
   - GET /api/users/2 (show skills array)
   - POST /api/users/2/skills/3 (add skill)
   - GET /api/users/2/skills (verify)

5. **Requirement 5: One-to-Many** (1 minute)
   - GET /api/users/province/Kigali City (location → users)
   - POST /api/requests (user → request)

6. **Requirement 7: existsBy** (1 minute)
   - GET /api/locations/exists/province-code/KGL
   - GET /api/users/exists/email/admin@admin.com

7. **Requirement 8: Users by Province** (1.5 minutes)
   - GET /api/users/province-code/KGL
   - GET /api/users/province/Kigali City
   - GET /api/users/volunteers/province/Kigali City

8. **Bonus: Show Dashboard** (30 seconds)
   - GET /api/admin/dashboard/stats

---

## 🔥 PRO TIPS FOR PRESENTATION

### Before You Start:
1. ✅ Make sure application is running
2. ✅ Test all APIs once before presentation
3. ✅ Have Postman collection imported
4. ✅ Organize requests in folders
5. ✅ Close unnecessary tabs/applications

### During Presentation:
1. 🎯 **Speak while clicking**: Explain what you're testing before sending request
2. 📊 **Show responses**: Scroll through JSON to highlight key fields
3. 🔍 **Point out relationships**: "See this locationId? It's a foreign key"
4. ⚡ **Be confident**: If something fails, explain why and move on
5. 📝 **Reference code**: "This is implemented in UserRepository line 25"

### What to Say for Each Requirement:

**Requirement 2 (Save Location)**:
> "I'm creating a new location with province, district, and sector. The locationId is auto-generated. This establishes a One-to-Many relationship with users through the location_id foreign key."

**Requirement 3 (Pagination)**:
> "Here I'm using Spring Data JPA's Pageable interface. I'm requesting page 0 with 5 records, sorted by district. Notice the response includes totalPages and totalElements. This improves performance by loading data in chunks instead of all at once."

**Requirement 4 (Many-to-Many)**:
> "This demonstrates the Many-to-Many relationship between User and Skill. I'm adding skill ID 3 to user ID 2. Behind the scenes, this creates a record in the user_skills join table with columns user_id and skill_id."

**Requirement 7 (existsBy)**:
> "The existsByProvinceCode method checks if a province code exists without loading the entire entity. It returns a boolean and uses a COUNT query, which is more efficient than findBy methods."

**Requirement 8 (Users by Province)**:
> "I've implemented two ways to retrieve users by province: by province code and by province name. This uses JPQL with a JOIN between users and locations tables. The query is: SELECT u FROM User u WHERE u.location.provinceCode = :provinceCode"

---

## 🐛 Troubleshooting

### Issue: "Connection Refused"
**Solution**: Make sure Spring Boot app is running on port 8081

### Issue: "404 Not Found"
**Solution**: Check the URL path matches your controller mappings

### Issue: "500 Internal Server Error"
**Solution**: Check application logs in console

### Issue: Empty Response
**Solution**: Database might be empty. Check if DataInitializer ran successfully

### Issue: Foreign Key Constraint Error
**Solution**: Make sure referenced entities exist (e.g., location must exist before creating user)

---

## 📋 Quick Reference - All Important Endpoints

### Locations
- `GET /api/locations` - Get all locations
- `POST /api/locations` - Create location
- `GET /api/locations/{id}` - Get by ID
- `GET /api/locations/province/{province}` - Get by province
- `GET /api/locations/exists/province-code/{code}` - Check exists
- `GET /api/locations/search?province=X&page=0&size=5&sortBy=district` - Paginated search

### Users
- `GET /api/users` - Get all users
- `GET /api/users/{id}` - Get by ID
- `GET /api/users/province/{province}` - Get by province name ⭐
- `GET /api/users/province-code/{code}` - Get by province code ⭐
- `GET /api/users/volunteers/province/{province}` - Get volunteers by province
- `GET /api/users/exists/email/{email}` - Check email exists ⭐
- `GET /api/users/exists/phone/{phone}` - Check phone exists ⭐
- `POST /api/users/{userId}/skills/{skillId}` - Add skill (Many-to-Many) ⭐
- `GET /api/users/{userId}/skills` - Get user skills
- `DELETE /api/users/{userId}/skills/{skillId}` - Remove skill
- `GET /api/users/search?role=X&province=Y&page=0&size=10&sortBy=name` - Paginated search ⭐

### Skills
- `GET /api/skills` - Get all skills
- `POST /api/skills` - Create skill
- `GET /api/skills/{id}` - Get by ID

### Requests
- `GET /api/requests` - Get all requests
- `POST /api/requests` - Create request
- `GET /api/requests/{id}` - Get by ID
- `PUT /api/requests/{id}` - Update request

### Assignments
- `GET /api/assignments` - Get all assignments
- `POST /api/assignments` - Create assignment
- `GET /api/assignments/{id}` - Get by ID
- `PATCH /api/assignments/{id}/complete` - Complete assignment

### Admin
- `GET /api/admin/dashboard/stats` - Get statistics

⭐ = **Critical for requirements demonstration**

---

## 🎓 Sample Answers to Expected Questions

**Q: "How does pagination improve performance?"**
A: "Pagination loads data in small chunks instead of loading all records at once. For example, if we have 1000 users, without pagination we'd load all 1000 into memory. With pagination (size=10), we only load 10 records per request. This reduces memory usage, speeds up database queries using SQL LIMIT/OFFSET, and improves user experience."

**Q: "Explain the Many-to-Many relationship"**
A: "In my system, a User can have multiple Skills, and a Skill can belong to multiple Users. This requires a join table called user_skills with two foreign keys: user_id and skill_id. The composite primary key (user_id, skill_id) prevents duplicate relationships. I implemented this using @ManyToMany annotation with @JoinTable in the User entity."

**Q: "What's the difference between existsBy and findBy?"**
A: "existsBy returns only a boolean (true/false) and uses a COUNT query like 'SELECT COUNT(*) > 0'. findBy loads the entire entity into memory. existsBy is more efficient when you only need to check if something exists, like validating if an email is already registered."

**Q: "Show me the SQL generated for users by province"**
A: "The JPQL query 'SELECT u FROM User u WHERE u.location.provinceCode = :provinceCode' generates SQL like: 'SELECT u.* FROM users u INNER JOIN locations l ON u.location_id = l.location_id WHERE l.province_code = ?'. It performs an inner join between users and locations tables."

---

## ✅ Final Checklist Before Presentation

- [ ] Application is running (check http://localhost:8081)
- [ ] Postman collection imported
- [ ] All requests tested at least once
- [ ] Database has sample data
- [ ] ERD image is ready to show
- [ ] Code editor open (to show code if asked)
- [ ] PROJECT_REQUIREMENTS_ANALYSIS.md ready for reference
- [ ] Confident and ready to explain each requirement

---

## 🎯 Time Management (12-minute presentation)

- Introduction: 1 minute
- ERD Explanation: 1 minute
- Postman Demos: 8 minutes
- Questions: 2 minutes

**Good luck with your presentation! 🚀**
