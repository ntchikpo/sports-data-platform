import requests
import pandas as pd

API_KEY = "123"
ID_LIGUE = "4334"

url = f"https://www.thesportsdb.com/api/v1/json/{API_KEY}/lookup_all_teams.php?id={ID_LIGUE}"
reponse = requests.get(url)
donnees = reponse.json()
equipes = donnees.get("teams", [])

df = pd.DataFrame(equipes)
print(df.shape)
print(df[["strTeam", "strStadium", "strCountry", "intFormedYear"]].head())