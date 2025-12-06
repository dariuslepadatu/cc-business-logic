from fastapi import FastAPI, HTTPException
from pydantic import BaseModel
from typing import List
import os

app = FastAPI(title=os.getenv("PROJECT_NAME", "Example Project"))

@app.get("/")
def read_root():
    return {"message": f"Hello from {os.getenv("PROJECT_NAME", "Example Project")}!"}






