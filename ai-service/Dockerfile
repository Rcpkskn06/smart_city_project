FROM python:3.9-slim

# Görüntü işleme (OpenCV) için sistem kütüphaneleri
RUN apt-get update && apt-get install -y \
    libgl1 \
    libglib2.0-0 \
    && rm -rf /var/lib/apt/lists/*

WORKDIR /app

# Önce gereksinimleri kopyala ve yükle (Cache avantajı sağlar)
COPY requirements.txt .
RUN pip install --no-cache-dir -r requirements.txt

# Sonra kodları kopyala
COPY . .

# FastAPI'yi başlat
CMD ["uvicorn", "main:app", "--host", "0.0.0.0", "--port", "8000"]