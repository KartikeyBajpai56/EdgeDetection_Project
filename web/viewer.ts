const img = document.getElementById("frame") as HTMLImageElement;
const stats = document.getElementById("stats") as HTMLElement;

fetch("sample_frame_base64.txt")
  .then(r => r.text())
  .then(base64 => {
    if (base64 && base64.trim().length > 0) {
      img.src = "data:image/png;base64," + base64.trim();
      stats.innerText = "Loaded sample frame (base64).";
    } else {
      stats.innerText = "No sample frame found. Put a base64 PNG in sample_frame_base64.txt";
    }
  })
  .catch(e => { stats.innerText = "Error loading frame: " + e; });
