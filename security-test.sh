H=${1:-http://localhost:8080}  # run against an empty database
t(){ printf '%-42s %s (want %s)\n' "$1" "$(curl -s -o /dev/null -w '%{http_code}' "${@:3}")" "$2"; }
J='-H Content-Type:application/json'
t "home page is public" 200 $H/
t "entries without login" 401 $H/api/entries
t "register alice" 201 $J -d '{"username":"alice","password":"password123"}' $H/api/users
t "register bob" 201 $J -d '{"username":"bob_1","password":"password456"}' $H/api/users
t "duplicate name" 409 $J -d '{"username":"alice","password":"password123"}' $H/api/users
t "short password" 400 $J -d '{"username":"carol","password":"x"}' $H/api/users
t "no user listing" 401 $H/api/users
t "wrong password" 401 -u alice:nope12345 $H/api/entries
ID=$(curl -s -u alice:password123 $J -d '{"title":"mine","content":"secret","mood":"Calm"}' $H/api/entries | python3 -c 'import sys,json;print(json.load(sys.stdin)["id"])')
t "alice edits own entry" 200 -u alice:password123 -X PUT $J -d '{"title":"mine2","content":"s"}' $H/api/entries/$ID
t "bob edits alice's entry" 404 -u bob_1:password456 -X PUT $J -d '{"title":"hack","content":""}' $H/api/entries/$ID
t "bob deletes alice's entry" 404 -u bob_1:password456 -X DELETE $H/api/entries/$ID
t "blank title" 400 -u alice:password123 $J -d '{"title":" ","content":""}' $H/api/entries
echo "bob sees: $(curl -s -u bob_1:password456 $H/api/entries)"
t "alice deletes own" 204 -u alice:password123 -X DELETE $H/api/entries/$ID
