# block3-profiles 🌐

## 🚀 Description

In this exercise, I have created a Spring Boot project that loads different properties depending on the environment profile:

- local 🌱

- INT ⚙️

- PRO 🏢

## ✅ Tasks Completed
1️⃣ Environment Configuration Files

I created three separate configuration files:

application-local.yml

application-INT.yml

application-PRO.yml

In each file, I defined the bd.url property with different values:
Profile	bd.url
local localhost:5432
INT int.nter.com:5432
PRO pro.nter.com:5432


I can activate a profile in multiple ways:

In the main application.yml:

spring:
profiles:
active: local


Or from the command line / IDE configuration:

-Dspring.profiles.active=PRO