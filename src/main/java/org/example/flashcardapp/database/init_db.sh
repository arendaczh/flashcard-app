#!/bin/bash

sudo pacman -S postgresql
sudo -u postgres initdb --locale en_US.UTF-8 -D /var/lib/postgres/data
sudo systemctl start postgresql
sudo systemctl enable postgresql

sudo -u postgres psql -c "CREATE USER myuser4 WITH PASSWORD 'silly_password';"
sudo -u postgres psql -c "alter user myuser4 with superuser;"
sudo -u postgres psql -c "CREATE DATABASE myapp4 OWNER myuser4;"
export PGPASSWORD="silly_password"
psql -U myuser4 -h localhost -d myapp4 -f db.sql
unset PGPASSWORD

echo "init_db - OK"
