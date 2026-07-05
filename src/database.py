import pandas as pd
from sqlalchemy import create_engine

# Paramètres de connexion à ta base PostgreSQL locale
# Adapte "postgres", "ton_mot_de_passe" à tes vrais identifiants
DATABASE_URL = "postgresql://postgres:2005@localhost:5432/sports_data"


def get_engine():
    """Crée et retourne la connexion à la base de données."""
    return create_engine(DATABASE_URL)


def sauvegarder_equipes(df: pd.DataFrame):
    """Sauvegarde le DataFrame des équipes dans la table 'equipes'."""
    engine = get_engine()
    df.to_sql("equipes", engine, if_exists="replace", index=False)
    print(f"{len(df)} équipes sauvegardées dans la base.")


if __name__ == "__main__":
    import requests

    API_KEY = "123"
    ID_LIGUE = "4334"
    url = f"https://www.thesportsdb.com/api/v1/json/{API_KEY}/lookup_all_teams.php?id={ID_LIGUE}"
    reponse = requests.get(url)
    donnees = reponse.json()
    equipes = donnees.get("teams", [])

    df = pd.DataFrame(equipes)
    sauvegarder_equipes(df)