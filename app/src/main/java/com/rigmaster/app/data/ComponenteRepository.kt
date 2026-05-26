package com.rigmaster.app.data

import com.rigmaster.app.models.Componente

object ComponenteRepository {

    private val todos = listOf(
        // CPUs
        Componente(1, "Intel Core i9-14900K", "cpu", 589.0, listOf("24 núcleos", "125W TDP", "LGA1700")),
        Componente(2, "AMD Ryzen 9 7950X3D", "cpu", 699.0, listOf("16 núcleos", "120W TDP", "AM5")),
        Componente(3, "Intel Core i7-14700K", "cpu", 409.0, listOf("20 núcleos", "125W TDP", "LGA1700")),
        Componente(4, "AMD Ryzen 5 7600X", "cpu", 249.0, listOf("6 núcleos", "105W TDP", "AM5")),
        Componente(5, "AMD Ryzen 7 7700X", "cpu", 299.0, listOf("8 núcleos", "105W TDP", "AM5")),
        Componente(6, "Intel Core i5-14600K", "cpu", 319.0, listOf("14 núcleos", "125W TDP", "LGA1700")),
        // GPUs
        Componente(7, "NVIDIA RTX 4090", "gpu", 1599.0, listOf("24GB GDDR6X", "450W", "389mm"), false, "⚠ No cabe en el chasis"),
        Componente(8, "NVIDIA RTX 4080 Super", "gpu", 999.0, listOf("16GB GDDR6X", "320W", "342mm")),
        Componente(9, "AMD Radeon RX 7900 XTX", "gpu", 950.0, listOf("24GB GDDR6", "355W", "287mm")),
        Componente(10, "NVIDIA RTX 4070 Ti Super", "gpu", 799.0, listOf("16GB GDDR6X", "285W", "305mm")),
        Componente(11, "AMD Radeon RX 7600", "gpu", 269.0, listOf("8GB GDDR6", "165W", "215mm")),
        Componente(12, "NVIDIA RTX 4060 Ti", "gpu", 399.0, listOf("8GB GDDR6", "165W", "240mm")),
        // RAM
        Componente(13, "G.Skill Trident Z5 NEO 64GB", "ram", 189.0, listOf("DDR5-6000", "CL36", "2x32GB")),
        Componente(14, "Corsair Vengeance 32GB", "ram", 99.0, listOf("DDR5-5600", "CL36", "2x16GB")),
        Componente(15, "Kingston Fury Beast 16GB", "ram", 55.0, listOf("DDR5-5200", "CL40", "2x8GB")),
        Componente(16, "G.Skill Ripjaws 32GB DDR4", "ram", 79.0, listOf("DDR4-3600", "CL16", "2x16GB")),
        Componente(17, "Corsair Dominator 128GB", "ram", 399.0, listOf("DDR5-6400", "CL32", "4x32GB")),
        // Placas Base
        Componente(18, "ASUS ROG Strix X670E-E", "mobo", 450.0, listOf("AM5", "DDR5", "PCIe 5.0")),
        Componente(19, "MSI MAG X670E Tomahawk", "mobo", 299.0, listOf("AM5", "DDR5", "ATX")),
        Componente(20, "Gigabyte Z790 Aorus Elite AX", "mobo", 279.0, listOf("LGA1700", "DDR5", "ATX")),
        Componente(21, "ASUS Prime B650M-A", "mobo", 179.0, listOf("AM5", "DDR5", "mATX")),
        Componente(22, "MSI PRO Z790-A WiFi", "mobo", 229.0, listOf("LGA1700", "DDR5", "ATX")),
        // SSDs
        Componente(23, "Samsung 990 Pro 2TB NVMe", "ssd", 149.0, listOf("7450 MB/s", "M.2 PCIe 4.0")),
        Componente(24, "WD Black SN850X 1TB", "ssd", 99.0, listOf("7300 MB/s", "M.2 PCIe 4.0")),
        Componente(25, "Crucial T700 4TB NVMe", "ssd", 349.0, listOf("12400 MB/s", "PCIe 5.0")),
        Componente(26, "Seagate Barracuda 4TB HDD", "ssd", 79.0, listOf("HDD", "5400 RPM", "SATA")),
        Componente(27, "Kingston KC3000 2TB", "ssd", 129.0, listOf("7000 MB/s", "M.2 PCIe 4.0")),
        // PSUs
        Componente(28, "Corsair RM850x 80+ Gold", "psu", 129.0, listOf("850W", "Full Modular")),
        Componente(29, "EVGA SuperNOVA 1000 G6", "psu", 189.0, listOf("1000W", "80+ Gold", "Full Modular")),
        Componente(30, "be quiet! Dark Power 13 1000W", "psu", 249.0, listOf("1000W", "80+ Titanium")),
        Componente(31, "Seasonic Focus GX-750", "psu", 109.0, listOf("750W", "80+ Gold", "Semi-Modular")),
        Componente(32, "Thermaltake Toughpower PF3 850W", "psu", 149.0, listOf("850W", "80+ Platinum")),
        // Gabinetes
        Componente(33, "Lian Li PC-O11 Dynamic EVO", "case", 159.0, listOf("Mid Tower", "E-ATX", "USB-C")),
        Componente(34, "Fractal Design Torrent", "case", 189.0, listOf("Full Tower", "ATX", "Airflow")),
        Componente(35, "NZXT H9 Flow", "case", 149.0, listOf("Mid Tower", "ATX", "Vidrio templado")),
        Componente(36, "Phanteks Eclipse G360A", "case", 99.0, listOf("Mid Tower", "ATX", "Mesh front")),
        Componente(37, "Corsair 4000D Airflow", "case", 104.0, listOf("Mid Tower", "ATX", "Alta ventilación")),
        // Enfriamiento
        Componente(38, "Corsair H150i Elite LCD 360mm", "cool", 219.0, listOf("360mm AIO", "LCD pantalla", "RGB")),
        Componente(39, "Noctua NH-D15", "cool", 99.0, listOf("Air cooler", "6 heatpipes", "165mm alto")),
        Componente(40, "ARCTIC Liquid Freezer III 280", "cool", 89.0, listOf("280mm AIO", "Bajo ruido")),
        Componente(41, "be quiet! Dark Rock Pro 5", "cool", 89.0, listOf("Air cooler", "250W TDP")),
        Componente(42, "NZXT Kraken Elite 360", "cool", 269.0, listOf("360mm AIO", "LCD pantalla", "RGB"))
    )

    fun getAll() = todos

    fun getPorCategoria(cat: String) =
        if (cat == "all") todos else todos.filter { it.categoria == cat }

    fun buscar(query: String, cat: String = "all"): List<Componente> {
        val base = if (cat == "all") todos else todos.filter { it.categoria == cat }
        return if (query.isEmpty()) base
        else base.filter { it.nombre.contains(query, ignoreCase = true) }
    }
}
