from fastapi import FastAPI, HTTPException
from pydantic import BaseModel
from typing import List

app = FastAPI(title="Example FastAPI Server")

@app.get("/")
def read_root():
    return {"message": "Hello from FastAPI!"}






