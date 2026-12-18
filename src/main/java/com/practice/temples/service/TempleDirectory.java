package com.practice.temples.service;

import com.practice.temples.model.Temple;
import java.util.List;
import java.util.Locale;

public class TempleDirectory {
    private final List<Temple> temples = List.of(
      new Temple(1,"Sri Venkateswara Swamy Temple","Lord Venkateswara (Vishnu)","Tirupati",
        "Tirumala","Tirumala, Tirupati District, Andhra Pradesh",
        "The Tirumala shrine is an ancient Vaishnavite pilgrimage centre. The Tirupati District government describes traditions of construction under the Thondaman king and later contributions during the Chola, Pandya and Vijayanagara periods. Temple rites are traditionally associated with Sri Ramanujacharya.",
        "Situated on the Seshachalam hill range, the temple is one of India's most visited pilgrimage destinations and is administered by Tirumala Tirupati Devasthanams (TTD).",
        "Vaishnavite temple",List.of("Seven Hills / Seshachalam Hills","Sri Venkateswara worship","TTD-administered pilgrimage centre"),
        "Tirupati District Government — Religious Tourism","https://tirupati.ap.gov.in/religious-tourism/"),
      new Temple(2,"Sri Mallikarjuna Swamy Temple","Lord Mallikarjuna (Shiva) and Goddess Bhramaramba","Nandyal",
        "Srisailam","Srisailam, Nandyal District, Andhra Pradesh",
        "Srisailam is an ancient Shaivite and Shakta pilgrimage centre on the Nallamala hills beside the Krishna River. Its sacred traditions connect the Mallikarjuna Jyotirlinga with the Bhramaramba Shakti Peetha. The temple complex received patronage from several historical dynasties.",
        "The shrine is revered as one of the twelve Jyotirlingas and is also associated with the Shakti Peetha tradition.",
        "Shaivite and Shakta temple",List.of("Mallikarjuna Jyotirlinga","Bhramaramba shrine","Nallamala hill setting","Krishna River region"),
        "AP Endowments Department — Temple portal","https://tms.ap.gov.in/"),
      new Temple(3,"Sri Durga Malleswara Swamy Varla Devasthanam","Goddess Kanaka Durga and Lord Malleswara","NTR",
        "Indrakeeladri, Vijayawada","Indrakeeladri Hill, Vijayawada, Andhra Pradesh",
        "The district government account describes the Kanaka Durga tradition in which the Goddess, worshipped as Mahishasura Mardini, shines on Indrakeeladri. The temple is closely connected with the sacred landscape beside the Krishna River.",
        "The temple is especially known for the Navaratri / Dasara celebrations and the many forms of the Goddess worshipped during the festival.",
        "Shakta temple",List.of("Indrakeeladri hill","Krishna River nearby","Navaratri / Dasara celebrations","Kanaka Durga shrine"),
        "Krishna District Government — Endowment Temples","https://krishna.ap.gov.in/endowments/"),
      new Temple(4,"Sri Kalahasteeswara Swamy Temple","Lord Shiva (Kalahasteeswara)","Tirupati",
        "Srikalahasti","Srikalahasti, Tirupati District, Andhra Pradesh",
        "Srikalahasti is a historic Shaivite pilgrimage town. The temple's traditional account is associated with the devotion of a spider (Sri), serpent (Kala) and elephant (Hasti), from which the place is popularly understood to derive its name.",
        "The temple is widely known for its Vayu Lingam tradition and its association with the Pancha Bhoota Sthalams.",
        "Shaivite temple",List.of("Vayu Lingam tradition","Pancha Bhoota Sthalam","Historic temple town"),
        "AP Endowments Department — Temple portal","https://tms.ap.gov.in/"),
      new Temple(5,"Sri Varaha Lakshmi Narasimha Swamy Temple","Lord Varaha Lakshmi Narasimha","Visakhapatnam",
        "Simhachalam","Simhachalam Hill, Visakhapatnam, Andhra Pradesh",
        "Simhachalam is an important hill shrine dedicated to Varaha Lakshmi Narasimha. The temple's architecture and inscriptions reflect layers of historical patronage, including the Eastern Ganga and Vijayanagara periods.",
        "The presiding deity combines Varaha and Narasimha aspects of Vishnu. The annual Chandanotsavam is a major event in the temple calendar.",
        "Vaishnavite temple",List.of("Hilltop temple","Varaha-Narasimha form","Chandanotsavam","Historic stone architecture"),
        "AP Endowments Department — Temple portal","https://tms.ap.gov.in/"),
      new Temple(6,"Sri Veera Venkata Satyanarayana Swamy Temple","Lord Veera Venkata Satyanarayana Swamy","Kakinada",
        "Annavaram","Ratnagiri Hill, Annavaram, Kakinada District, Andhra Pradesh",
        "The temple is situated on Ratnagiri hill near Annavaram. The shrine's development is associated with the modern history of the Annavaram temple institution and the growth of Satyanarayana Swamy worship as a major pilgrimage tradition.",
        "The temple is particularly known for Satyanarayana Vratam performed by devotees and families.",
        "Vaishnavite temple",List.of("Ratnagiri hill location","Satyanarayana Vratam","Panoramic setting near Pampa River region"),
        "AP Endowments Department — Temple portal","https://tms.ap.gov.in/"),
      new Temple(7,"Sri Venkateswara Swamy Temple","Lord Venkateswara","West Godavari",
        "Dwaraka Tirumala","Dwaraka Tirumala, West Godavari District, Andhra Pradesh",
        "Dwaraka Tirumala is a well-known Vaishnavite shrine. Local temple tradition associates the place with the sage Dwaraka, who is believed to have worshipped Lord Venkateswara here.",
        "Often called Chinna Tirupati, the shrine is an important regional centre for Venkateswara worship.",
        "Vaishnavite temple",List.of("Known as Chinna Tirupati","Venkateswara worship","Regional pilgrimage centre"),
        "AP Endowments Department — Temple portal","https://tms.ap.gov.in/"),
      new Temple(8,"Sri Varasiddhi Vinayaka Swamy Temple","Lord Ganesha","Chittoor",
        "Kanipakam","Kanipakam, Irala Mandal, Chittoor District, Andhra Pradesh",
        "The temple tradition tells of three brothers who discovered a self-manifested (swayambhu) Ganesha idol in a well. The water source and the continuously revered idol are central to the temple's sthala-purana.",
        "Kanipakam is a major Ganesha pilgrimage centre, known for devotees seeking the deity's blessings and for the annual Brahmotsavams.",
        "Ganapatya temple",List.of("Swayambhu Ganesha tradition","Temple tank / well association","Annual Brahmotsavams"),
        "Chittoor District Government — Tourism","https://chittoor.ap.gov.in/tourism/"),
      new Temple(9,"Sri Mahanandiswara Swamy Temple","Lord Shiva (Mahanandiswara)","Nandyal",
        "Mahanandi","Mahanandi, Nandyal District, Andhra Pradesh",
        "Mahanandi is an ancient Shaivite shrine in the Nallamala region. The temple is associated with the Nandi tradition and is known for its historic temple complex and sacred water tanks.",
        "The temple is noted for its natural spring-fed pushkarinis and is one of the region's important Shiva pilgrimage destinations.",
        "Shaivite temple",List.of("Sacred pushkarinis","Nallamala region","Historic Shiva shrine"),
        "AP Endowments Department — Temple portal","https://tms.ap.gov.in/"),
      new Temple(10,"Sri Bhimeswara Swamy Temple","Lord Shiva (Bhimeswara)","Dr. B. R. Ambedkar Konaseema",
        "Draksharamam","Draksharamam, Konaseema District, Andhra Pradesh",
        "Draksharamam is a historic temple town and an important Shaivite centre. The Bhimeswara temple is associated with the Chalukya period and is traditionally counted among the Pancharama Kshetras.",
        "The temple is revered as one of the Pancharama temples and is also associated with the Manikyamba shrine.",
        "Shaivite temple",List.of("Pancharama Kshetra","Bhimeswara shrine","Manikyamba shrine","Historic temple architecture"),
        "AP Endowments Department — Temple portal","https://tms.ap.gov.in/")
    );

    public List<Temple> getAll(){ return temples; }
    public List<Temple> search(String query, String district){
        String q=query==null?"":query.trim().toLowerCase(Locale.ROOT);
        String d=district==null?"":district.trim();
        return temples.stream()
          .filter(t -> d.isEmpty() || t.getDistrict().equalsIgnoreCase(d))
          .filter(t -> q.isEmpty() || (t.getName()+" "+t.getDeity()+" "+t.getDistrict()+" "+
             t.getLocality()+" "+t.getHistory()+" "+t.getSignificance()).toLowerCase(Locale.ROOT).contains(q))
          .toList();
    }
    public List<String> getDistricts(){
        return temples.stream().map(Temple::getDistrict).distinct().sorted().toList();
    }
    public Temple findById(int id){
        return temples.stream().filter(t->t.getId()==id).findFirst().orElse(null);
    }
}
