# 🚀 STEP-BY-STEP GUIDE: Run & Test Your Project

## ⚠️ PREREQUISITES (Check These First)

### 1. Check Java Installation
Open Command Prompt (cmd) and run:
```bash
java -version
```

**Expected Output:**
```
java version "17.0.x" or "21.0.x"
```

**If not installed:**
- Download Java 17 or 21 from: https://adoptium.net/
- Install and restart computer

---

### 2. Check PostgreSQL Installation
Open Command Prompt and run:
```bash
psql --version
```

**Expected Output:**
```
psql (PostgreSQL) 14.x or higher
```

**If not installed:**
- Download from: https://www.postgresql.org/download/windows/
- Install with default settings
- Remember your password (you set it as: 0000000000)

---

### 3. Check Maven Installation
Open Command Prompt and run:
```bash
mvn -version
```

**Expected Output:**
```
Apache Maven 3.x.x
```

**If not installed:**
- Don't worry! Your project has Maven Wrapper (mvnw.cmd)
- You can use `mvnw` instead of `mvn`

---

## 📊 STEP 1: Setup PostgreSQL Database (5 minutes)

### Option A: Using pgAdmin (GUI - Easier)

1. **Open pgAdmin 4** (installed with PostgreSQL)

2. **Connect to PostgreSQL Server**
   - Click on "Servers" → "PostgreSQL"
   - Enter password: `0000000000`

3. **Create Database**
   - Right-click "Databases"
   - Select "Create" → "Database"
   - Database name: `community_support`
   - Click "Save"

4. **Verify Database Created**
   - You should see "community_support" in the database list

---

### Option B: Using Command Line (Terminal)

1. **Open Command Prompt as Administrator**

2. **Connect to PostgreSQL**
```bash
psql -U postgres
```
Enter password when prompted: `0000000000`

3. **Create Database**
```sql
CREATE DATABASE community_support;
```

**Expected Output:**
```
CREATE DATABASE
```

4. **Verify Database**
```sql
\l
```
You should see `community_support` in the list

5. **Exit psql**
```sql
\q
```

---

## 🏃 STEP 2: Run Your Spring Boot Application

### Method 1: Using Maven Wrapper (Recommended)

1. **Open Command Prompt**

2. **Navigate to Project Directory**
```bash
cd "c:\External\Study\Web-Tech And Internet\Mid-Term\community-support-system"
```

3. **Run the Application**
```bash
mvnw.cmd spring-boot:run
```

**OR** (if above doesn't work):
```bash
.\mvnw.cmd spring-boot:run
```

---

### Method 2: Using Maven (if installed)

```bash
cd "c:\External\Study\Web-Tech And Internet\Mid-Term\community-support-system"
mvn spring-boot:run
```

---

### Method 3: Using IDE (IntelliJ IDEA / Eclipse)

**IntelliJ IDEA:**
1. Open project in IntelliJ
2. Find `CommunitySupportSystemApplication.java`
3. Right-click → "Run 'CommunitySupportSystemApplication'"

**Eclipse:**
1. Open project in Eclipse
2. Find `CommunitySupportSystemApplication.java`
3. Right-click → "Run As" → "Java Application"

---

## ✅ STEP 3: Verify Application Started Successfully

### Watch the Console Output

You should see these messages (in order):

```
  .   ____          _            __ _ _
 /\\ / ___'_ __ _ _(_)_ __  __ _ \ \ \ \
( ( )\___ | '_ | '_| | '_ \/ _` | \ \ \ \
 \\/  ___)| |_)| | | | | || (_| |  ) ) ) )
  '  |____| .__|_| |_|_| |_\__, | / / / /
 =========|_|==============|___/=/_/_/_/
 :: Spring Boot ::                (v3.x.x)

2024-XX-XX INFO  --- Starting CommunitySupportSystemApplication
2024-XX-XX INFO  --- Tomcat initialized with port 8081
2024-XX-XX INFO  --- HikariPool-1 - Starting...
2024-XX-XX INFO  --- HikariPool-1 - Start completed.
2024-XX-XX INFO  --- Hibernate: create table if not exists locations...
2024-XX-XX INFO  --- Hibernate: create table if not exists users...
2024-XX-XX INFO  --- Hibernate: create table if not exists skills...
2024-XX-XX INFO  --- Hibernate: create table if not exists requests...
2024-XX-XX INFO  --- Hibernate: create table if not exists assignments...
2024-XX-XX INFO  --- Initializing sample data...
2024-XX-XX INFO  --- Sample data initialized successfully
2024-XX-XX INFO  --- Started CommunitySupportSystemApplication in X.XXX seconds
```

### ✅ SUCCESS INDICATORS:

Look for these lines:
- ✅ `Tomcat initialized with port 8081`
- ✅ `HikariPool-1 - Start completed` (Database connected)
- ✅ `Started CommunitySupportSystemApplication` (Application running)

### ❌ ERROR INDICATORS:

If you see these, check troubleshooting section:
- ❌ `Connection refused` → PostgreSQL not running
- ❌ `database "community_support" does not exist` → Create database
- ❌ `password authentication failed` → Wrong password
- ❌ `Port 8081 already in use` → Another app using port 8081

---

## 🌐 STEP 4: Test in Web Browser

### Test 1: Check Application is Running

Open your web browser and go to:
```
http://localhost:8081
```

**Expected Result:**
- You might see a Whitelabel Error Page (this is OK!)
- OR a blank page (this is OK!)
- The important thing is you DON'T see "This site can't be reached"

---

### Test 2: Access Swagger UI (Interactive API Documentation)

Open browser and go to:
```
http://localhost:8081/swagger-ui.html
```

**Expected Result:**
You should see a beautiful interactive API documentation page with:
- 🏦 Locations
- 👥 Users
- 🎯 Skills
- 📋 Requests
- 📌 Assignments
- 👨‍💼 Admin

**This is the BEST way to test your APIs!**

---

### Test 3: Get All Locations (Simple API Test)

Open browser and go to:
```
http://localhost:8081/api/locations
```

**Expected Result:**
You should see JSON data like:
```json
[
  {
    "locationId": 1,
    "province": "Kigali City",
    "district": "Gasabo",
    "sector": "Remera",
    "cell": "Rukiri I",
    "village": "Amahoro",
    "provinceCode": "KGL"
  },
  {
    "locationId": 2,
    "province": "Eastern Province",
    "district": "Rwamagana",
    ...
  }
]
```

---

### Test 4: Get All Users

Open browser and go to:
```
http://localhost:8081/api/users
```

**Expected Result:**
JSON array with user data

---

### Test 5: Get All Skills

Open browser and go to:
```
http://localhost:8081/api/skills
```

**Expected Result:**
JSON array with skills like:
```json
[
  {
    "skillId": 1,
    "skillName": "Plumbing",
    "description": "Fixing pipes and water systems"
  },
  {
    "skillId": 2,
    "skillName": "Electrical Work",
    "description": "Electrical repairs and installations"
  }
]
```

---

### Test 6: Dashboard Statistics

Open browser and go to:
```
http://localhost:8081/api/admin/dashboard/stats
```

**Expected Result:**
```json
{
  "totalUsers": 10,
  "totalVolunteers": 5,
  "totalCitizens": 4,
  "totalRequests": 8,
  "openRequests": 3,
  "completedRequests": 2,
  "activeAssignments": 3
}
```

---

## 🧪 STEP 5: Test Using Swagger UI (Interactive Testing)

### Why Use Swagger?
- ✅ No need for Postman initially
- ✅ Interactive interface
- ✅ Test all APIs easily
- ✅ See request/response formats

### How to Use Swagger:

1. **Open Swagger UI**
   ```
   http://localhost:8081/swagger-ui.html
   ```

2. **Test GET Request (Easy)**
   - Click on "🏦 Locations"
   - Click on "GET /api/locations"
   - Click "Try it out"
   - Click "Execute"
   - See the response below

3. **Test POST Request (Create Location)**
   - Click on "🏦 Locations"
   - Click on "POST /api/locations"
   - Click "Try it out"
   - Edit the JSON:
   ```json
   {
     "province": "Western Province",
     "district": "Rubavu",
     "sector": "Gisenyi",
     "cell": "Umuganda",
     "village": "Karongi",
     "provinceCode": "WP"
   }
   ```
   - Click "Execute"
   - See the response with auto-generated ID

4. **Test Pagination**
   - Click on "🏦 Locations"
   - Click on "GET /api/locations/search"
   - Click "Try it out"
   - Fill in parameters:
     - province: `Kigali`
     - page: `0`
     - size: `5`
     - sortBy: `district`
   - Click "Execute"
   - See paginated response

5. **Test existsBy**
   - Click on "🏦 Locations"
   - Click on "GET /api/locations/exists/province-code/{provinceCode}"
   - Click "Try it out"
   - Enter: `KGL`
   - Click "Execute"
   - Should return: `true`

6. **Test Users by Province**
   - Click on "👥 Users"
   - Click on "GET /api/users/province/{province}"
   - Click "Try it out"
   - Enter: `Kigali City`
   - Click "Execute"
   - See all users from Kigali

---

## 🔍 STEP 6: Verify Database Tables Created

### Using pgAdmin:

1. Open pgAdmin 4
2. Navigate to: Servers → PostgreSQL → Databases → community_support → Schemas → public → Tables
3. You should see these tables:
   - ✅ locations
   - ✅ users
   - ✅ skills
   - ✅ requests
   - ✅ assignments
   - ✅ user_skills

4. Right-click on "users" → "View/Edit Data" → "All Rows"
5. You should see sample data

---

### Using Command Line:

```bash
psql -U postgres -d community_support
```

Then run:
```sql
-- List all tables
\dt

-- View locations data
SELECT * FROM locations;

-- View users data
SELECT * FROM users;

-- View skills data
SELECT * FROM skills;

-- Count records
SELECT COUNT(*) FROM users;
SELECT COUNT(*) FROM locations;
SELECT COUNT(*) FROM skills;

-- Exit
\q
```

---

## ✅ VERIFICATION CHECKLIST

Check all these:

### Application Status:
- [ ] Application started without errors
- [ ] Console shows "Started CommunitySupportSystemApplication"
- [ ] No red error messages in console

### Database Status:
- [ ] PostgreSQL is running
- [ ] Database "community_support" exists
- [ ] Tables are created (6 tables)
- [ ] Sample data is loaded

### Web Browser Tests:
- [ ] http://localhost:8081 responds (even if error page)
- [ ] http://localhost:8081/swagger-ui.html shows API docs
- [ ] http://localhost:8081/api/locations returns JSON data
- [ ] http://localhost:8081/api/users returns JSON data
- [ ] http://localhost:8081/api/skills returns JSON data

### API Tests (Swagger):
- [ ] Can GET all locations
- [ ] Can POST new location
- [ ] Can test pagination
- [ ] Can test existsBy
- [ ] Can get users by province

---

## 🐛 TROUBLESHOOTING

### Problem 1: "Connection refused" or "Could not connect to database"

**Solution:**
1. Check if PostgreSQL is running:
   - Open Services (Windows + R → type `services.msc`)
   - Find "postgresql-x64-XX"
   - Status should be "Running"
   - If not, right-click → Start

2. Check database exists:
   ```bash
   psql -U postgres
   \l
   ```
   If "community_support" not in list, create it:
   ```sql
   CREATE DATABASE community_support;
   ```

---

### Problem 2: "Port 8081 already in use"

**Solution:**
1. Find what's using port 8081:
   ```bash
   netstat -ano | findstr :8081
   ```

2. Kill the process:
   ```bash
   taskkill /PID <PID_NUMBER> /F
   ```

3. OR change port in `application.properties`:
   ```properties
   server.port=8082
   ```

---

### Problem 3: "password authentication failed for user postgres"

**Solution:**
1. Update password in `application.properties`:
   ```properties
   spring.datasource.password=YOUR_ACTUAL_PASSWORD
   ```

2. OR reset PostgreSQL password:
   - Open pgAdmin
   - Right-click PostgreSQL server → Properties
   - Change password

---

### Problem 4: Application starts but no data

**Solution:**
1. Check console for "Sample data initialized successfully"
2. If not, check `DataInitializer.java` ran
3. Manually insert data using Swagger POST requests

---

### Problem 5: "mvnw.cmd is not recognized"

**Solution:**
1. Make sure you're in the project directory:
   ```bash
   cd "c:\External\Study\Web-Tech And Internet\Mid-Term\community-support-system"
   ```

2. Use full path:
   ```bash
   .\mvnw.cmd spring-boot:run
   ```

3. OR use Maven if installed:
   ```bash
   mvn spring-boot:run
   ```

---

## 🎯 QUICK TEST SCRIPT (Copy & Paste)

Open Command Prompt and run these commands one by one:

```bash
# 1. Navigate to project
cd "c:\External\Study\Web-Tech And Internet\Mid-Term\community-support-system"

# 2. Check Java
java -version

# 3. Check PostgreSQL
psql --version

# 4. Create database (if needed)
psql -U postgres -c "CREATE DATABASE community_support;"

# 5. Run application
mvnw.cmd spring-boot:run
```

Wait for "Started CommunitySupportSystemApplication"

Then open browser:
- http://localhost:8081/swagger-ui.html
- http://localhost:8081/api/locations
- http://localhost:8081/api/users

---

## 📱 QUICK BROWSER TEST URLs

Copy these URLs and test in browser:

```
✅ Swagger UI (Best for testing):
http://localhost:8081/swagger-ui.html

✅ Get All Locations:
http://localhost:8081/api/locations

✅ Get All Users:
http://localhost:8081/api/users

✅ Get All Skills:
http://localhost:8081/api/skills

✅ Get All Requests:
http://localhost:8081/api/requests

✅ Get All Assignments:
http://localhost:8081/api/assignments

✅ Dashboard Stats:
http://localhost:8081/api/admin/dashboard/stats

✅ Get All Provinces:
http://localhost:8081/api/locations/provinces

✅ Check Province Code Exists:
http://localhost:8081/api/locations/exists/province-code/KGL

✅ Get Users by Province:
http://localhost:8081/api/users/province/Kigali City

✅ Get Users by Province Code:
http://localhost:8081/api/users/province-code/KGL

✅ Get Volunteers Count:
http://localhost:8081/api/users/count/volunteers

✅ Get Citizens Count:
http://localhost:8081/api/users/count/citizens
```

---

## 🎉 SUCCESS! What's Next?

Once everything is working:

1. ✅ **Import Postman Collection**
   - File: `PRESENTATION-COLLECTION.postman_collection.json`

2. ✅ **Test All Requirements**
   - Follow `POSTMAN_PRESENTATION_GUIDE.md`

3. ✅ **Practice Presentation**
   - Follow `PRESENTATION_CHEAT_SHEET.md`

4. ✅ **Review Documentation**
   - Read `PROJECT_REQUIREMENTS_ANALYSIS.md`

---

## 🆘 STILL HAVING ISSUES?

### Check These:

1. **Java Version**: Must be 17 or higher
   ```bash
   java -version
   ```

2. **PostgreSQL Running**: Check Services
   ```bash
   services.msc
   ```

3. **Database Exists**: Check in pgAdmin or psql
   ```bash
   psql -U postgres -l
   ```

4. **Correct Directory**: Must be in project root
   ```bash
   dir
   ```
   Should see: `mvnw.cmd`, `pom.xml`, `src` folder

5. **Console Errors**: Read the error messages carefully

---

## 📞 EMERGENCY COMMANDS

If everything fails, try this sequence:

```bash
# Stop any running Java processes
taskkill /F /IM java.exe

# Navigate to project
cd "c:\External\Study\Web-Tech And Internet\Mid-Term\community-support-system"

# Clean and rebuild
mvnw.cmd clean install

# Run application
mvnw.cmd spring-boot:run
```

---

**YOU'RE READY! 🚀**

Once you see "Started CommunitySupportSystemApplication" and can access http://localhost:8081/swagger-ui.html, you're good to go!
