from fastapi import FastAPI, File, UploadFile
from ultralytics import YOLO
import io
from PIL import Image
import uvicorn

# 1. FastAPI Uygulamasını Başlat
app = FastAPI()

# 2. YOLOv8 Modelini Yükle (Dosya yoksa otomatik indirir)
model = YOLO('yolov8n.pt')

@app.post("/analyze-traffic")
async def analyze_traffic(file: UploadFile = File(...)):
    # Resmi oku
    request_object_content = await file.read()
    img = Image.open(io.BytesIO(request_object_content))

    # YOLOv8 ile tahmin et (Araç sınıfları: car, motorcycle, bus, truck)
    result = model.predict(source=img, classes=[2,3,5,7], conf=0.25)

    # Sonuçları say
    detections = result[0].boxes
    vehicle_count = len(detections)

    # Durumu belirle
    status = "DENSE" if vehicle_count > 20 else "NORMAL"

    return {
        "junctionName": "Virtual-Intersection-1",
        "vehicleCount": vehicle_count,
        "status": status
    }

# 3. Sunucuyu Çalıştır
if __name__ == "__main__":
    uvicorn.run(app, host="0.0.0.0", port=8000)