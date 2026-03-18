package com.community.supportsystem.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.servers.Server;
import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("🤝 Community Support System API")
                        .version("3.0.0")
                        .description("## 🌟 Simple REST API for Community Help\n\n" +
                                "A clean REST API connecting citizens with volunteers for community assistance in Rwanda.\n\n" +
                                "### ✅ **Features:**\n" +
                                "- **Simple Registration** - Instant activation, no email verification\n" +
                                "- **User Management** - Citizens, Volunteers, Admins\n" +
                                "- **Request System** - Create and manage help requests\n" +
                                "- **Assignment System** - Assign volunteers to requests\n" +
                                "- **Skills Management** - Volunteer capabilities\n" +
                                "- **Location Tracking** - Rwanda administrative divisions\n" +
                                "- **Notifications** - User alerts\n\n" +
                                "### 📊 **API Endpoints:**\n" +
                                "- **🔐 Auth** - Register, Login\n" +
                                "- **👥 Users** - Full CRUD operations\n" +
                                "- **📝 Requests** - Help request management\n" +
                                "- **🤝 Assignments** - Volunteer assignments\n" +
                                "- **🎯 Skills** - Skills CRUD\n" +
                                "- **🏛️ Locations** - Rwanda locations\n" +
                                "- **🔔 Notifications** - User notifications\n" +
                                "- **🔧 Admin** - Dashboard stats\n\n" +
                                "### 🚀 **Quick Start:**\n" +
                                "1. Register a user via `/api/auth/register`\n" +
                                "2. Login via `/api/auth/login`\n" +
                                "3. Create requests, assignments, etc.\n\n" +
                                "**No authentication required - All endpoints are open for development!**")
                        .contact(new Contact()
                                .name("Community Support Team")
                                .email("support@community.rw"))
                        .license(new License()
                                .name("MIT License")
                                .url("https://opensource.org/licenses/MIT")))
                .servers(List.of(
                        new Server()
                                .url("http://localhost:8081")
                                .description("🔧 Local Development Server")
                ));
    }
}
