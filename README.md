# Hospital-to-Clinic Referral System

**Live System:** [https://hostpitaltoclinicfrontend.netlify.app/login.html](https://hostpitaltoclinicfrontend.netlify.app/login.html)

---

## Story Behind the Solution

So on the 1st of October my child got bitten by a dog, and as a result I had to go to Kalafong Hospital for treatment. After that I was referred to Lotus Gardens Clinic for a second dose of the rabies vaccine. While I was at Lotus, they were not even aware that there was someone there for a second dose of the rabies vaccine, as I had no appointment for that.

After hours at the clinic, it was finally my turn to see the nurse, and the nurse went to the pharmacy looking for the vaccine. Unfortunately, the relevant department at Kalafong did not notify the clinic that they had referred a patient to them. As a result, the pharmacy had to make a copy of my referral letter so that they could send it as evidence when they ordered the vaccine from Kalafong for the third dose, and I had to be referred back to Kalafong as an emergency because the vaccine is time sensitive and could not wait another day.

This is the reason why I feel like the hospital-to-clinic referral system is important. The system is going to notify the relevant hospital department so that they can expect an order from that clinic, and the clinic so that they can expect the patient and have the necessary medication in stock.

## Where the Process Broke Down

The relevant department at Kalafong did not notify the clinic that it had referred a patient there.

| What Was Missing | What It Caused |
|---|---|
| A notice to the clinic that a patient was coming | The clinic was not expecting my child for the second dose |
| Advance warning to prepare medication | The pharmacy still had to order the vaccine from Kalafong |
| A shared record of the referral between the two facilities | My referral letter had to be copied and sent as evidence |
| Time to fix the gap | An emergency referral back to Kalafong, after hours of waiting |

When treatment is time-sensitive, a missed message can put a patient at risk. That is why I believe a hospital-to-clinic referral system is important.

## Who Uses It

- **Doctor:** signs in, completes the referral form (some fields are filled in automatically) and submits it.
- **Admin:** adds, updates and deletes users.

## System Testing

To test the system, sign in, submit a referral form, then open the receiving facility's notification page.

### Login Details

**System link:** [Open Hospital-to-Clinic Referral System](https://hostpitaltoclinicfrontend.netlify.app/login.html)

| Role | Username | Password |
|---|---|---|
| Doctor | dr_maseko | Doctor@123 |
| Admin | admin | 12345 |

### Test Steps

1. Open the system link.
2. Sign in with the doctor account.
3. Complete the referral form and submit it.
4. Open the notification page for the facility to see the message sent by the system.

## Viewing the Notification

After submitting a referral form, go to https://ntfy.sh/LotusrefNotif to see the notification for Lotus Gardens Clinic.

For another facility, change the part after the slash:

1. Take only the first part of the facility name (for Lotus Gardens, that is Lotus).
2. Add refNotif to the end of it.
3. Open https://ntfy.sh/ followed by that word.

### Facility Notification Pages

| Facility | Notification Page |
|---|---|
| Lotus Gardens Clinic | [https://ntfy.sh/LotusrefNotif](https://ntfy.sh/LotusrefNotif) |
| Kalafong Hospital | [https://ntfy.sh/KalafongrefNotif](https://ntfy.sh/KalafongrefNotif) |

**Note:** type capital letters as shown.
