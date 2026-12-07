import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.Executors;

/**
 * Saathi Digital - Digital Literacy Portal for Elderly Citizens
 * Single-file Java website. Requires JDK 17+ (no external Java libraries).
 *
 * Run: javac DigitalLiteracyPortal.java
 *      java DigitalLiteracyPortal
 * Open: http://localhost:8080
 */
public class DigitalLiteracyPortal {
    private static final String HTML = """
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>Saathi Digital | Digital Literacy Portal</title>
<style>
:root{--navy:#19364f;--teal:#438d80;--mint:#eaf5f1;--ink:#263b4d;--muted:#6d7d89;--line:#e2ebea;--bg:#f8fbfa}
*{box-sizing:border-box}body{margin:0;font-family:Arial,sans-serif;color:var(--ink);background:var(--bg);line-height:1.65}
header{background:white;border-bottom:1px solid var(--line);padding:15px 5%;display:flex;justify-content:space-between;align-items:center;gap:18px;position:sticky;top:0;z-index:5;flex-wrap:wrap}
.brand{font-size:22px;font-weight:bold;color:var(--navy)}.brand span{color:var(--teal)}
nav{display:flex;gap:7px;flex-wrap:wrap}nav button,.access{border:0;background:white;color:var(--navy);padding:10px 12px;border-radius:8px;cursor:pointer;font-weight:bold}nav button:hover,nav button.active{background:var(--mint);color:var(--teal)}
main{max-width:1150px;margin:30px auto;padding:0 20px}.hero{padding:44px;border-radius:22px;background:linear-gradient(115deg,#eaf5f1,#eef4f8);display:grid;grid-template-columns:1.2fr .8fr;gap:25px;align-items:center}
.eyebrow{font-size:12px;letter-spacing:1.5px;color:var(--teal);font-weight:bold}.hero h1{font-size:clamp(34px,5vw,52px);line-height:1.12;color:var(--navy);margin:12px 0}.hero h1 em{color:var(--teal);font-style:normal}.hero p{font-size:18px;color:var(--muted);max-width:620px}
.hero-art{background:white;border-radius:24px;min-height:230px;display:grid;place-items:center;font-size:100px;box-shadow:0 12px 35px #18364f12}
.btn{display:inline-block;border:0;border-radius:9px;padding:12px 18px;background:var(--navy);color:white;font-weight:bold;cursor:pointer;margin:5px 5px 5px 0}.btn.alt{background:white;color:var(--navy);border:1px solid var(--line)}.btn.green{background:var(--teal)}
.stats,.cards{display:grid;grid-template-columns:repeat(4,1fr);gap:15px;margin:22px 0}.stat,.card,.panel{background:white;border:1px solid var(--line);border-radius:15px;padding:20px}.stat strong{display:block;font-size:26px;color:var(--navy)}.stat span{color:var(--muted);font-size:14px}
h2{color:var(--navy);margin:10px 0}h3{color:var(--navy);margin:8px 0}.cards{grid-template-columns:repeat(3,1fr)}.card{cursor:pointer;transition:.15s}.card:hover{transform:translateY(-3px);box-shadow:0 10px 25px #18364f12}.emoji{font-size:32px}.card p,.muted{color:var(--muted)}.tag{font-size:12px;color:var(--teal);font-weight:bold}
.page{display:none}.page.active{display:block}.page-head{margin-bottom:22px}.page-head h1{font-size:36px;color:var(--navy);margin:5px 0}
.lesson{display:flex;gap:14px;padding:13px 0;border-bottom:1px solid var(--line);align-items:flex-start}.number{background:var(--mint);color:var(--teal);border-radius:50%;min-width:32px;height:32px;display:grid;place-items:center;font-weight:bold}
.tip{background:#f0f7f3;padding:16px;border-radius:10px;margin:18px 0}.warning{background:#fff6e8;border:1px solid #f1dfbd;color:#745b31;padding:15px;border-radius:10px;margin:15px 0}
input[type=number]{padding:11px;border:1px solid #ccd8d8;border-radius:8px;width:100%;max-width:260px}
label.option{display:block;padding:9px 0;cursor:pointer}.two{display:grid;grid-template-columns:1.2fr .8fr;gap:15px}
.result{padding:14px;border-radius:9px;background:var(--mint);margin-top:12px;display:none}
.video-wrap{position:relative;width:100%;padding-top:56.25%;background:#102a3b;border-radius:14px;overflow:hidden;margin:14px 0}.video-wrap iframe{position:absolute;inset:0;width:100%;height:100%;border:0}
.step-list{padding-left:22px}.step-list li{padding:6px 0}.pill{display:inline-block;background:var(--mint);color:var(--teal);padding:4px 10px;border-radius:30px;font-size:12px;font-weight:bold}
.progress{height:10px;background:#e8eeee;border-radius:20px;overflow:hidden}.progress>div{height:100%;background:var(--teal);width:0}
.question{padding:12px 0}.question h3{font-size:17px}.quiz-option{display:block;padding:8px 10px;margin:5px 0;border:1px solid var(--line);border-radius:8px;background:#fff;cursor:pointer}.quiz-option:hover{background:var(--mint)}
.access-panel{position:fixed;right:15px;top:75px;background:white;padding:15px;border:1px solid var(--line);border-radius:12px;box-shadow:0 10px 30px #0002;z-index:10;display:none}
footer{text-align:center;padding:30px;background:#eef4f2;color:var(--muted);margin-top:50px;font-size:13px}
button:focus,a:focus,input:focus{outline:3px solid #8fc7bb;outline-offset:2px}
body.large-text{font-size:19px}body.large-text .card p,body.large-text .panel p{font-size:18px}
@media(max-width:750px){.hero{grid-template-columns:1fr;padding:25px}.hero-art{min-height:130px;font-size:65px}.stats{grid-template-columns:repeat(2,1fr)}.cards{grid-template-columns:1fr 1fr}.two{grid-template-columns:1fr}header{position:static}}
@media(max-width:480px){.cards{grid-template-columns:1fr}.page-head h1{font-size:29px}main{padding:0 13px}}
</style>
</head>
<body>
<header>
 <div class="brand">✦ Saathi <span>Digital</span></div>
 <nav>
  <button class="active" onclick="showPage('home',this)">Home</button>
  <button onclick="showPage('lessons',this)">Learn</button>
  <button onclick="showPage('practice',this)">Practice</button>
  <button onclick="showPage('safety',this)">Cyber Safety</button>
  <button onclick="showPage('services',this)">Services</button>
  <button onclick="showPage('quiz',this)">25-Question Quiz</button>
 </nav>
 <button class="access" onclick="toggleAccessibility()">Aa Accessibility</button>
</header>
<div class="access-panel" id="accessPanel">
 <b>Accessibility settings</b><br><br>
 <button class="btn alt" onclick="changeText(1)">A+ Larger text</button>
 <button class="btn alt" onclick="changeText(-1)">A- Smaller text</button>
 <button class="btn alt" onclick="readPage()">🔊 Read page aloud</button>
 <button class="btn alt" onclick="speechSynthesis.cancel()">Stop reading</button>
</div>
<main>
<section id="home" class="page active">
 <div class="hero"><div><div class="eyebrow">YOUR FRIENDLY DIGITAL COMPANION</div>
 <h1>Technology is for <em>everyone.</em></h1>
 <p>Learn to use your smartphone, make safer digital payments and stay protected online — one simple step at a time.</p>
 <button class="btn" onclick="showPage('lessons')">Start learning →</button>
 <button class="btn alt" onclick="showPage('safety')">Explore safety tips</button>
 <p style="font-size:13px">✓ Simple language &nbsp; ✓ Learn at your own pace &nbsp; ✓ Safe practice</p></div>
 <div class="hero-art">👵📱</div></div>
 <div class="stats">
  <div class="stat"><strong>11</strong><span>Simple lessons</span></div>
  <div class="stat"><strong id="doneCount">0</strong><span>Lessons completed</span></div>
  <div class="stat"><strong>25</strong><span>Quiz questions</span></div>
  <div class="stat"><strong>🔊</strong><span>Read aloud support</span></div>
 </div>
 <h2>Where would you like to begin?</h2>
 <div class="cards">
  <div class="card" onclick="showPage('lessons')"><div class="emoji">📱</div><h3>Digital Basics</h3><p>Smartphones, internet and WhatsApp made easy.</p></div>
  <div class="card" onclick="showPage('practice')"><div class="emoji">💳</div><h3>Digital Payments</h3><p>Understand UPI and QR payments safely.</p></div>
  <div class="card" onclick="showPage('safety')"><div class="emoji">🛡️</div><h3>Cyber Safety</h3><p>Recognise scams, fake KYC and suspicious links.</p></div>
 </div>
 <div class="panel"><h2>Your learning progress</h2><div class="progress"><div id="homeProgress"></div></div><p id="progressText" class="muted">Complete a lesson to begin tracking your progress.</p></div>
</section>

<section id="lessons" class="page">
 <div class="page-head"><div class="eyebrow">LEARNING LIBRARY</div><h1>Explore simple lessons</h1><p class="muted">Select a lesson, watch the video inside this website and follow the steps. Mark it complete when finished.</p></div>
 <div id="lessonCards" class="cards"></div>
 <div id="lessonDetail" class="panel" style="display:none"></div>
</section>

<section id="practice" class="page">
 <div class="page-head"><div class="eyebrow">LEARN BY DOING</div><h1>Understand digital payments</h1><p class="muted">Learn the process first. Then try the sample payment simulation without using real money.</p></div>
 <div class="warning">🔒 Practice simulation only. No real payment will be made. Never enter your actual UPI PIN, OTP, debit-card details or bank details on this website.</div>
 <div class="panel">
  <h2>What is UPI?</h2>
  <p>UPI means <b>Unified Payments Interface</b>. It is a system in India that lets a person send or receive money directly between bank accounts using a supported UPI app. You can use a UPI ID, a mobile number registered for UPI, or a QR code, depending on the app and recipient.</p>
  <p><b>Important:</b> Saathi Digital is only a learning website. It does not connect to a bank, create UPI accounts or transfer money.</p>
 </div>
 <div class="two">
  <div class="panel">
   <h2>How to start using a UPI app</h2>
   <ol class="step-list">
    <li><b>Choose an official app:</b> Download a UPI app such as BHIM or your bank's official app from the official app store. Check the developer name carefully.</li>
    <li><b>Use your bank-registered mobile number:</b> The SIM linked to your bank account should be active in the phone. The app may send an SMS to verify it. Follow the app's instructions.</li>
    <li><b>Set an app passcode:</b> Create a secure screen/app lock. Do not share it with anyone.</li>
    <li><b>Select your bank:</b> Choose the bank where you hold an account. The app will try to find accounts linked to your verified mobile number.</li>
    <li><b>Set your UPI PIN securely:</b> Follow the bank/app's official process. Some banks require debit-card details or another supported verification method. Enter sensitive details only inside the genuine bank/UPI app.</li>
   </ol>
   <div class="tip">💡 The exact screens can differ between BHIM, bank apps and other UPI apps. Never follow instructions from an unknown caller.</div>
  </div>
  <div class="panel">
   <h2>How to send money using UPI</h2>
   <ol class="step-list">
    <li>Open your trusted UPI app and unlock it.</li>
    <li>Choose <b>Send Money</b> or <b>Pay</b>.</li>
    <li>Choose the recipient using their UPI ID, eligible mobile number, bank details or QR code.</li>
    <li>Enter the amount. Read the recipient's displayed name carefully.</li>
    <li>Check the amount and recipient again. If anything is wrong, cancel.</li>
    <li>Only if you intend to send the money, enter your UPI PIN inside the official app to authorise the payment.</li>
    <li>Wait for confirmation and check the transaction history.</li>
   </ol>
   <div class="warning">A UPI PIN is used to authorise money leaving your account. You do not enter your UPI PIN to receive money. Never tell it to another person.</div>
  </div>
 </div>
 <div class="two">
  <div class="panel">
   <h2>How to pay by scanning a QR code</h2>
   <ol class="step-list">
    <li>Ask the shopkeeper for their payment QR code, or use a QR code from a trusted bill.</li>
    <li>Open your UPI app and select <b>Scan QR</b> or <b>Scan & Pay</b>.</li>
    <li>Point your phone camera at the QR code.</li>
    <li>Wait for the app to show the recipient's name. Check that it matches the shop or person you intend to pay.</li>
    <li>Enter the amount if it is not already filled in.</li>
    <li>Check the recipient and amount one last time. Enter your UPI PIN only if you want to send the payment.</li>
    <li>Wait for the success message and keep the transaction reference.</li>
   </ol>
  </div>
  <div class="panel">
   <h2>How to receive money</h2>
   <ol class="step-list">
    <li>Share your UPI ID or your own payment QR code with the person who is paying you.</li>
    <li>Ask the sender to check your displayed name before paying.</li>
    <li>Check your own UPI app or bank account for the incoming credit.</li>
    <li>Do not trust screenshots or messages alone as proof of payment.</li>
   </ol>
   <div class="tip">Remember: You never need to scan a stranger's QR code or enter your PIN just to receive money.</div>
  </div>
 </div>
 <div class="panel">
  <h2>What if a payment is pending or fails?</h2>
  <p>Do not immediately pay again. Open the transaction history in your UPI app and check whether the payment is pending, failed or successful. If money was debited but the recipient did not receive it, note the transaction reference and contact your bank or app provider using official support details. Do not share your PIN or OTP with support callers.</p>
 </div>
 <div class="panel">
  <h2>Try a sample UPI payment</h2>
  <p class="muted">This is only a demonstration. It does not contact a bank or move money.</p>
  <p>Sample recipient: <b>Ravi General Store (fictional)</b></p>
  <label for="amount">Sample amount (₹)</label><br><input id="amount" type="number" value="250" min="1" max="5000">
  <p>Payment method: <b>Sample UPI</b></p><button class="btn green" onclick="reviewPayment()">Review sample payment</button>
  <div id="paymentResult" class="result"></div>
 </div>
</section>

<section id="safety" class="page">
 <div class="page-head"><div class="eyebrow">PAUSE · CHECK · PROTECT</div><h1>Your safety comes first.</h1><p class="muted">Scammers may use fear, urgency or exciting offers. Learn the warning signs.</p></div>
 <div class="cards">
  <div class="card"><div class="emoji">🔑</div><h3>OTP and PIN fraud</h3><p>Never share an OTP, UPI PIN, ATM PIN or password — even with someone claiming to be from your bank.</p></div>
  <div class="card"><div class="emoji">🎣</div><h3>Phishing messages</h3><p>Unexpected links may lead to fake websites designed to steal personal or banking information.</p></div>
  <div class="card"><div class="emoji">📄</div><h3>Fake KYC warnings</h3><p>Messages threatening immediate account closure may be fake. Contact your provider through official channels.</p></div>
  <div class="card"><div class="emoji">📲</div><h3>Remote access scams</h3><p>Never install screen-sharing apps because an unknown caller tells you to.</p></div>
 </div>
 <div class="panel"><h2>Think you may have been scammed?</h2><p>Contact your bank immediately using its official number. In India, report cyber financial fraud by calling <b>1930</b> or visiting the National Cyber Crime Reporting Portal.</p><a class="btn" href="https://cybercrime.gov.in/" target="_blank" rel="noopener">Official cybercrime portal ↗</a></div>
</section>

<section id="services" class="page">
 <div class="page-head"><div class="eyebrow">EVERYDAY DIGITAL LIFE</div><h1>Useful services, made simpler.</h1><p class="muted">Understand the steps before using online services. Always use official websites and apps.</p></div>
 <div class="cards">
  <div class="card"><div class="emoji">🏦</div><h3>Online banking</h3><p>Reach your bank through its official app or website. Keep passwords private and log out on shared devices.</p></div>
  <div class="card"><div class="emoji">🏛️</div><h3>Government services</h3><p>Check the official government department website. Read eligibility and document requirements carefully.</p></div>
  <div class="card"><div class="emoji">🧾</div><h3>Bill payments</h3><p>Confirm the consumer number, bill period and amount. Save the receipt after successful payment.</p></div>
  <div class="card"><div class="emoji">▦</div><h3>QR payments</h3><p>Check the recipient name and amount. Do not scan unknown QR codes promising prizes or refunds.</p></div>
 </div>
 <div class="warning">Saathi Digital is an educational portal. It does not collect identity documents, banking credentials or payments.</div>
</section>

<section id="quiz" class="page">
 <div class="page-head"><div class="eyebrow">CHECK WHAT YOU KNOW</div><h1>Digital literacy quiz</h1><p class="muted">25 questions · 1 mark each. Select one answer for every question.</p></div>
 <div class="panel" id="quizPanel">
  <form id="quizForm"><div id="quizQuestions"></div><button class="btn green" type="submit">Submit all 25 answers</button></form>
  <div id="quizResult" class="result"></div>
  <button id="retryQuiz" class="btn alt" style="display:none" onclick="resetQuiz()">Try again</button>
 </div>
</section>
</main>
<footer><b>Saathi Digital — Digital Literacy Portal</b><br>Educational project · Helping everyone feel confident in a digital world.<br><span>Video content is embedded from its respective YouTube publisher. An internet connection is required.</span></footer>

<script>
const lessons = [
{id:'phone',title:'Getting Started with a Smartphone',cat:'Digital Basics',icon:'📱',mins:8,video:'KaD7tCKbiEY',videoTitle:'Smartphone Basics for Seniors',desc:'Learn the essential parts of a smartphone.',steps:['Press the side power button to wake the phone.','Swipe up or enter your screen lock to open it.','Tap an app icon once to open it.','Use the volume buttons to adjust sound.','Open Settings to adjust brightness, Wi-Fi and text size.'],tip:'Take your time. Practise these steps without changing anything important.'},
{id:'internet',title:'Using the Internet Safely',cat:'Digital Basics',icon:'🌐',mins:7,video:'KaD7tCKbiEY',videoTitle:'Smartphone basics and safe use',desc:'Understand websites, search engines and safe browsing.',steps:['Open a trusted browser such as Chrome.','Tap the address bar and type the website name.','Check the spelling of the website address.','Prefer official websites when searching for services.','Close pop-ups asking you to install unknown apps.'],tip:'A padlock symbol alone does not prove a website is trustworthy.'},
{id:'whatsapp',title:'WhatsApp Basics',cat:'Digital Basics',icon:'💬',mins:8,video:'KaD7tCKbiEY',videoTitle:'Smartphone basics for beginners',desc:'Learn to send messages, photos and make calls.',steps:['Open WhatsApp and choose a contact you know.','Type a message and press Send.','Use the attachment icon to send a photo or document.','Use the phone or video icon to make calls.','Do not forward unverified messages or share OTPs.'],tip:'Never share a verification code, even with someone claiming to be support.'},
{id:'upi',title:'Understanding UPI Payments',cat:'Digital Payments',icon:'💳',mins:12,video:'_eVFknJEWyY',videoTitle:'BHIM UPI payment tutorial (Hindi)',desc:'Understand UPI, account linking and safe money transfers.',steps:['Download a genuine UPI app from the official app store.','Verify your bank-registered mobile number as instructed by the app.','Choose your bank account and follow the official setup process.','Set your UPI PIN only inside the genuine app.','Choose Send Money, enter the recipient UPI ID or eligible mobile number, and enter the amount.','Check the recipient name and amount carefully.','Enter your UPI PIN only when you intend to send money.','Check transaction history for the final status.'],tip:'A UPI PIN authorises money leaving your account. Never share it, even with bank staff or customer support.'},
{id:'qr',title:'QR Codes: Scan with Care',cat:'Digital Payments',icon:'▦',mins:8,video:'lfJj5kUarbk',videoTitle:'Official BHIM Scan & Pay tutorial',desc:'Learn how to scan a merchant QR code and verify payment details.',steps:['Open your trusted UPI app and choose Scan QR.','Point the camera at the shopkeeper’s QR code.','Wait for the app to display the recipient name.','Check the name and enter the amount if needed.','Confirm the amount before proceeding.','Enter your UPI PIN only if you intend to pay.','Wait for confirmation and save the transaction reference.'],tip:'Scanning a QR code to receive money does not require your UPI PIN.'},
{id:'bank',title:'Online Banking Essentials',cat:'Digital Services',icon:'🏦',mins:8,video:'cIUJOIH0x4c',videoTitle:'BHIM UPI tutorial (English)',desc:'Use online banking carefully and protect your account.',steps:['Reach your bank using its official app or website.','Never follow banking links sent by unknown callers.','Keep your password private and strong.','Log out after using internet banking on a shared device.','Contact your bank through official contact details.'],tip:'Bank staff will never ask you to reveal your PIN, password or OTP.'},
{id:'government',title:'Finding Government Services',cat:'Digital Services',icon:'🏛️',mins:7,video:'KaD7tCKbiEY',videoTitle:'Smartphone and internet basics',desc:'Approach government websites and online services safely.',steps:['Search for the official government department website.','Check the web address belongs to the correct service.','Read eligibility, document and fee requirements.','Keep copies of application details and reference numbers.','Ask a trusted person if a request seems unusual.'],tip:'Do not share identity documents on an unverified website.'},
{id:'bills',title:'Paying Bills Online',cat:'Digital Services',icon:'🧾',mins:6,video:'cIUJOIH0x4c',videoTitle:'Digital payment basics',desc:'Understand safe electricity and phone bill payments.',steps:['Open the official service provider app or trusted payment app.','Enter the consumer or account number carefully.','Confirm name, bill period and amount.','Never share your PIN.','Save the receipt or transaction reference.'],tip:'If money is deducted but the bill remains unpaid, contact the provider before paying again.'},
{id:'phishing',title:'Spotting Phishing Messages',cat:'Cyber Safety',icon:'🛡️',mins:7,video:'KaD7tCKbiEY',videoTitle:'Smartphone safety basics',desc:'Recognise messages designed to steal your information.',steps:['Be careful with urgent messages about account blocking.','Do not tap links from unknown senders.','Check sender and website spelling independently.','Never provide passwords, card details, OTPs or PINs through a message link.','Report and delete suspicious messages.'],tip:'Pause before you tap. Urgency is a common trick used by scammers.'},
{id:'otp',title:'OTP and Fake KYC Scams',cat:'Cyber Safety',icon:'🔐',mins:6,video:'cIUJOIH0x4c',videoTitle:'Safe digital payment habits',desc:'Learn why OTPs are private and how fake KYC warnings work.',steps:['An OTP is a one-time code used to verify an action.','Never read an OTP aloud or share it.','Treat urgent SIM or bank disconnection calls with suspicion.','Do not install screen-sharing apps at an unknown caller’s request.','Contact your provider through official channels.'],tip:'If you did not start a transaction, do not share its OTP.'},
{id:'links',title:'Checking Suspicious Links',cat:'Cyber Safety',icon:'🔎',mins:5,video:'KaD7tCKbiEY',videoTitle:'Internet basics and safe browsing',desc:'Build a habit of checking links before opening them.',steps:['Do not open links from unknown messages.','Look for misspellings or extra words in website addresses.','Avoid shortened links you cannot verify.','Do not download files from unfamiliar websites.','Type a known official address yourself when unsure.'],tip:'A familiar logo can be copied. Check the website address.'}
];
const quiz = [
{q:'Someone calls and asks for your bank OTP. What should you do?',o:['Share it if they know your name.','Never share it with anyone.','Send it by text message.'],a:1,e:'An OTP is private. Never disclose it to callers or anyone else.'},
{q:'A message says your bank account will close unless you click a link. What is safest?',o:['Click quickly.','Forward it to friends.','Do not click; contact the bank through official channels.'],a:2,e:'Urgent messages and unknown links are common phishing techniques.'},
{q:'When is your UPI PIN normally required?',o:['To authorise a payment you are sending.','To receive money from a friend.','To claim a prize.'],a:0,e:'A UPI PIN authorises a debit/payment. It is not required to receive money.'},
{q:'What should you check before paying a QR code?',o:['Only the colour of the QR code.','Recipient name and amount.','Nothing; all QR codes are safe.'],a:1,e:'Always verify the displayed recipient and amount before authorising payment.'},
{q:'An unknown caller asks you to install a screen-sharing app. What should you do?',o:['Install it.','Give them your phone password.','Refuse and end the call.'],a:2,e:'Remote-access apps can let scammers view or control your device.'},
{q:'What does UPI stand for?',o:['Unified Payments Interface.','Universal Phone Internet.','United Payment Information.'],a:0,e:'UPI means Unified Payments Interface.'},
{q:'Which is the safest way to download a banking app?',o:['From a link sent by a stranger.','From the official app store after checking the publisher.','From any pop-up advertisement.'],a:1,e:'Use official app stores and verify the app publisher and name.'},
{q:'What should you do if money is debited but the payment shows pending?',o:['Pay again immediately.','Share your PIN with the shopkeeper.','Check transaction status and contact official bank/app support.'],a:2,e:'Check the transaction record and contact official support before retrying.'},
{q:'Does scanning a QR code to receive money require your UPI PIN?',o:['Yes, always.','No.','Only if a caller asks.'],a:1,e:'You do not enter a UPI PIN just to receive money.'},
{q:'What is a strong password?',o:['123456.','Your name and birth year.','A long, unique password that is hard to guess.'],a:2,e:'Use a unique password that is difficult to guess.'},
{q:'What should you do with an unexpected prize message asking for a fee?',o:['Pay immediately.','Treat it as suspicious and verify independently.','Send your bank details.'],a:1,e:'Prize scams often ask for fees or personal information.'},
{q:'Why should you log out of internet banking on a shared computer?',o:['To save battery.','To make the screen brighter.','To prevent another person accessing your account.'],a:2,e:'Logging out helps protect your banking session and account.'},
{q:'What is phishing?',o:['A type of phone charger.','A trick to steal information through fake messages or websites.','A safe way to update apps.'],a:1,e:'Phishing attempts to trick people into revealing private information.'},
{q:'What should you do before confirming a UPI payment?',o:['Check recipient name and amount.','Ignore the displayed name.','Ask a stranger for your PIN.'],a:0,e:'Check both the recipient and the amount before authorising.'},
{q:'Can you share your ATM PIN with a bank employee?',o:['Yes, if they ask politely.','Only over the phone.','No, never.'],a:2,e:'Your ATM PIN must remain secret.'},
{q:'Where should you check whether a UPI payment succeeded?',o:['Only in a forwarded screenshot.','In your UPI app transaction history or bank account.','In a random text message.'],a:1,e:'Check your own app or bank account, not someone else’s screenshot.'},
{q:'What is the safest response to a fake KYC warning?',o:['Click its link immediately.','Send identity documents to the sender.','Contact the provider using official contact details.'],a:2,e:'Verify KYC requests directly through official provider channels.'},
{q:'What does the browser address bar show?',o:['The website address.','Your bank PIN.','Your phone battery.'],a:0,e:'The address bar displays the website address or search query.'},
{q:'What should you do if a website address has spelling mistakes?',o:['Enter your password anyway.','Avoid it and find the official website independently.','Download its app.'],a:1,e:'Misspelled addresses may be fake websites.'},
{q:'What is an app update usually intended to do?',o:['Always collect your PIN.','Make the phone heavier.','Fix issues, improve features or security.'],a:2,e:'Updates can improve security and performance. Install them from official sources.'},
{q:'Which detail should never be shared with an unknown caller?',o:['Your UPI PIN or OTP.','The weather.','A public shop address.'],a:0,e:'Never share authentication codes or banking secrets.'},
{q:'What should you do if you suspect financial cyber fraud in India?',o:['Wait several weeks.','Contact your bank immediately and report via 1930 / cybercrime.gov.in.','Delete all transaction records.'],a:1,e:'Act quickly: contact your bank and report financial cyber fraud through official channels.'},
{q:'What is the purpose of a UPI transaction reference number?',o:['To reveal your password.','To unlock your phone.','To help identify and track a transaction when contacting support.'],a:2,e:'Keep the reference number for support or dispute follow-up.'},
{q:'Is a screenshot sent by another person enough proof that you received money?',o:['No, check your own bank or UPI app.','Yes, always.','Only if it has a logo.'],a:0,e:'Screenshots can be edited. Verify the credit in your own account.'},
{q:'What is the safest way to handle an unknown link?',o:['Open it to see what happens.','Avoid clicking and verify through an official source.','Enter your OTP first.'],a:1,e:'Do not open suspicious links. Navigate to official websites yourself.'}
];
let completed = new Set();
function showPage(id,button){
 document.querySelectorAll('.page').forEach(p=>p.classList.remove('active'));
 document.getElementById(id).classList.add('active');
 document.querySelectorAll('nav button').forEach(b=>b.classList.remove('active'));
 if(button)button.classList.add('active');
 if(id==='lessons')renderLessons();
 if(id==='quiz')renderQuiz();
 window.scrollTo(0,0);
}
function renderLessons(){
 const box=document.getElementById('lessonCards');
 box.innerHTML=lessons.map(l=>`<div class="card" onclick="openLesson('${l.id}')"><div class="emoji">${l.icon}</div><div class="tag">${l.cat} · ${l.mins} min</div><h3>${l.title}</h3><p>${l.desc}</p><b>${completed.has(l.id)?'✓ Completed':'Watch lesson →'}</b></div>`).join('');
 updateProgress();
}
function openLesson(id){
 const l=lessons.find(x=>x.id===id);const d=document.getElementById('lessonDetail');
 d.style.display='block';
 d.innerHTML=`<div class="tag">${l.cat} · ${l.mins} minutes</div><h2>${l.icon} ${l.title}</h2><p>${l.desc}</p>
 <h3>Watch the teaching video</h3><p class="muted">${l.videoTitle}. Press play to watch without leaving Saathi Digital.</p>
 <div class="video-wrap"><iframe src="https://www.youtube-nocookie.com/embed/${l.video}?rel=0" title="${l.videoTitle}" allow="accelerometer; autoplay; clipboard-write; encrypted-media; gyroscope; picture-in-picture; web-share" referrerpolicy="strict-origin-when-cross-origin" allowfullscreen></iframe></div>
 <h3>Step-by-step guide</h3>${l.steps.map((s,i)=>`<div class="lesson"><span class="number">${i+1}</span><span>${s}</span></div>`).join('')}
 <div class="tip">💡 <b>Remember:</b> ${l.tip}</div>
 <button class="btn" onclick="completeLesson('${l.id}')">${completed.has(l.id)?'✓ Lesson completed':'Mark lesson as complete'}</button>
 <button class="btn alt" onclick="speakLesson('${l.id}')">🔊 Read lesson aloud</button>`;
 d.scrollIntoView({behavior:'smooth',block:'start'});
}
function completeLesson(id){completed.add(id);renderLessons();openLesson(id);}
function updateProgress(){
 document.getElementById('doneCount').textContent=completed.size;
 const pct=Math.round(completed.size/lessons.length*100);
 document.getElementById('homeProgress').style.width=pct+'%';
 document.getElementById('progressText').textContent=completed.size+' of '+lessons.length+' lessons completed ('+pct+'%).';
}
function reviewPayment(){
 const amount=Number(document.getElementById('amount').value),r=document.getElementById('paymentResult');
 r.style.display='block';
 if(!Number.isFinite(amount)||amount<1||amount>5000){r.textContent='Please enter a sample amount between ₹1 and ₹5,000.';return;}
 r.innerHTML='<b>Sample payment review</b><br>Recipient: Ravi General Store (fictional)<br>Amount: ₹'+amount.toFixed(2)+'<br><br>This is a demonstration only. No payment has been initiated and no bank details were used. In a real app, verify the recipient and amount before entering your UPI PIN.';
}
function renderQuiz(){
 const box=document.getElementById('quizQuestions');
 if(box.dataset.ready==='yes')return;
 box.innerHTML=quiz.map((q,i)=>`<div class="question"><h3>${i+1}. ${q.q}</h3>${q.o.map((o,j)=>`<label class="quiz-option"><input type="radio" name="q${i}" value="${j}" required> ${o}</label>`).join('')}</div><hr>`).join('');
 box.dataset.ready='yes';
}
document.getElementById('quizForm').addEventListener('submit',function(e){
 e.preventDefault();let score=0,review='';
 quiz.forEach((q,i)=>{const chosen=document.querySelector('input[name="q'+i+'"]:checked');if(chosen&&Number(chosen.value)===q.a)score++;review+=`<p><b>${i+1}. ${scoreFor(chosen,q)}</b><br>${q.e}</p>`;});
 const pct=Math.round(score/quiz.length*100),r=document.getElementById('quizResult');
 let message=pct>=80?'Excellent work! You have a strong understanding of digital safety.':pct>=60?'Good effort. Review the explanations and try again.':'Keep practising. Read the lessons and attempt the quiz again.';
 r.style.display='block';r.innerHTML=`<h2>Your result: ${score} / 25 (${pct}%)</h2><p>${message}</p><hr>${review}`;
 document.getElementById('retryQuiz').style.display='inline-block';
 r.scrollIntoView({behavior:'smooth'});
});
function scoreFor(chosen,q){return chosen&&Number(chosen.value)===q.a?'✓ Correct':'✗ Correct answer: '+q.o[q.a];}
function resetQuiz(){document.getElementById('quizForm').reset();document.getElementById('quizResult').style.display='none';document.getElementById('retryQuiz').style.display='none';window.scrollTo(0,0);}
function toggleAccessibility(){const p=document.getElementById('accessPanel');p.style.display=p.style.display==='block'?'none':'block';}
function changeText(direction){document.body.classList.toggle('large-text',direction>0);}
function readPage(){const text=document.querySelector('.page.active').innerText;const utterance=new SpeechSynthesisUtterance(text);utterance.rate=.88;speechSynthesis.cancel();speechSynthesis.speak(utterance);}
function speakLesson(id){const l=lessons.find(x=>x.id===id);const text=l.title+'. '+l.desc+'. '+l.steps.join('. ')+'. Remember: '+l.tip;speechSynthesis.cancel();speechSynthesis.speak(new SpeechSynthesisUtterance(text));}
renderLessons();renderQuiz();
</script>
</body>
</html>
""";

    public static void main(String[] args) throws IOException {
        HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);
        server.createContext("/", DigitalLiteracyPortal::handle);
        server.setExecutor(Executors.newFixedThreadPool(10));
        server.start();
        System.out.println("Saathi Digital is running at http://localhost:8080");
        System.out.println("Press Ctrl+C to stop the server.");
    }

    private static void handle(HttpExchange exchange) throws IOException {
        byte[] response = HTML.getBytes(StandardCharsets.UTF_8);
        exchange.getResponseHeaders().set("Content-Type", "text/html; charset=UTF-8");
        exchange.getResponseHeaders().set("X-Content-Type-Options", "nosniff");
        exchange.sendResponseHeaders(200, response.length);
        try (var output = exchange.getResponseBody()) {
            output.write(response);
        }
    }
}
