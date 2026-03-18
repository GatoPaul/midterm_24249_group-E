# 🚀 QUICK START - Run Your Project NOW!

## ✅ GOOD NEWS - Your Setup is Ready!

✅ Java 17 is installed  
✅ PostgreSQL 18 is running  
✅ Project files are ready  

---

## 🎯 FOLLOW THESE STEPS EXACTLY:

### STEP 1: Open Command Prompt (2 minutes)

1. Press `Windows + R`
2. Type: `cmd`
3. Press Enter

---

### STEP 2: Navigate to Your Project

Copy and paste this command:
```bash
cd "c:\External\Study\Web-Tech And Internet\Mid-Term\community-support-system"
```

Press Enter

---

### STEP 3: Create Database (1 minute)

Copy and paste this command (it will ask for password):
```bash
"C:\Program Files\PostgreSQL\18\bin\psql.exe" -U postgres
```

When it asks for password, type: `0000000000` and press Enter

Then type this command:
```sql
CREATE DATABASE community_support;
```

Press Enter

Then type:
```sql
\q
```

Press Enter to exit

---

### STEP 4: Run Your Application (30 seconds)

In the same Command Prompt, copy and paste:
```bash
mvnw.cmd spring-boot:run
```

Press Enter

---

### STEP 5: Wait for Success Message (1-2 minutes)

Watch the console. You'll see lots of text scrolling.

**WAIT FOR THIS MESSAGE:**
```
Started CommunitySupportSystemApplication in X.XXX seconds
```

When you see this, your app is RUNNING! ✅

---

### STEP 6: Test in Browser (30 seconds)

Open your web browser (Chrome, Firefox, Edge) and go to:

**Option 1 - Swagger UI (BEST):**
```
http://localhost:8081/swagger-ui.html
```

You should see a beautiful API documentation page!

**Option 2 - Get Locations:**
```
http://localhost:8081/api/locations
```

You should see JSON data!

**Option 3 - Get Users:**
```
http://localhost:8081/api/users
```

You should see user data!

---

## 🎉 SUCCESS! What You Should See:

### In Command Prompt:
```
  .   ____          _            __ _ _
 /\\ / ___'_ __ _ _(_)_ __  __ _ \ \ \ \
( ( )\___ | '_ | '_| | '_ \/ _` | \ \ \ \
 \\/  ___)| |_)| | | | | || (_| |  ) ) ) )
  '  |____| .__|_| |_|_| |_\__, | / / / /
 =========|_|==============|___/=/_/_/_/

Started CommunitySupportSystemApplication in 15.234 seconds
```

### In Browser (Swagger UI):
- 🏦 Locations
- 👥 Users  
- 🎯 Skills
- 📋 Requests
- 📌 Assignments

---

## 🐛 IF YOU GET ERRORS:

### Error: "database community_support does not exist"
**Solution:** Go back to STEP 3 and create the database

### Error: "Port 8081 already in use"
**Solution:** 
```bash
netstat -ano | findstr :8081
taskkill /PID <NUMBER> /F
```
Then run STEP 4 again

### Error: "password authentication failed"
**Solution:** Update `src\main\resources\application.properties`
Change line:
```
spring.datasource.password=0000000000
```
To your actual PostgreSQL password

---

## 📋 QUICK TEST URLS (Copy & Paste in Browser)

Once app is running, test these:

```
✅ Swagger UI:
http://localhost:8081/swagger-ui.html

✅ All Locations:
http://localhost:8081/api/locations

✅ All Users:
http://localhost:8081/api/users

✅ All Skills:
http://localhost:8081/api/skills

✅ Dashboard Stats:
http://localhost:8081/api/admin/dashboard/stats

✅ Check Province Code Exists:
http://localhost:8081/api/locations/exists/province-code/KGL

✅ Users by Province:
http://localhost:8081/api/users/province/Kigali%20City

✅ Users by Province Code:
http://localhost:8081/api/users/province-code/KGL
```

---

## 🎯 NEXT STEPS AFTER IT'S RUNNING:

1. ✅ Test all URLs above in browser
2. ✅ Play with Swagger UI (click "Try it out" on any API)
3. ✅ Import Postman collection: `PRESENTATION-COLLECTION.postman_collection.json`
4. ✅ Read: `POSTMAN_PRESENTATION_GUIDE.md`
5. ✅ Practice your presentation

---

## 🆘 STILL STUCK?

### Check These:

1. **Is PostgreSQL running?**
   ```bash
   sc query postgresql-x64-18
   ```
   Should say: `STATE : 4 RUNNING`

2. **Is Java installed?**
   ```bash
   java -version
   ```
   Should show: `java version "17.0.12"`

3. **Are you in the right folder?**
   ```bash
   dir
   ```
   Should see: `mvnw.cmd`, `pom.xml`, `src`

---

## 💡 PRO TIP:

Keep the Command Prompt window open while testing!
Don't close it or your app will stop.

To stop the app: Press `Ctrl + C` in Command Prompt

---

## ✅ VERIFICATION CHECKLIST:

- [ ] Command Prompt is open
- [ ] Navigated to project folder
- [ ] Database created
- [ ] Application running (see "Started CommunitySupportSystemApplication")
- [ ] Browser shows Swagger UI at http://localhost:8081/swagger-ui.html
- [ ] Can see data at http://localhost:8081/api/locations

**IF ALL CHECKED - YOU'RE READY! 🚀**

---

## 📞 ALTERNATIVE METHOD (If mvnw.cmd doesn't work):

Try this instead:
```bash
cd "c:\External\Study\Web-Tech And Internet\Mid-Term\community-support-system"
java -jar target\community-support-system-0.0.1-SNAPSHOT.jar
```

If that doesn't work, build first:
```bash
mvnw.cmd clean package
java -jar target\community-support-system-0.0.1-SNAPSHOT.jar
```

---

**YOU'VE GOT THIS! 💪**

Just follow the steps one by one. Don't skip any step!
