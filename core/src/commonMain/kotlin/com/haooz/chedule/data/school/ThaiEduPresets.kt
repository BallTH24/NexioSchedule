package com.haooz.chedule.data.school

/**
 * Built-in WebView scraper presets for Thai educational systems:
 * - OBEC SGS secondary school student portal (`sgs6.bopp-obec.info`)
 * - Major Thai university registration portals (CU, KU, TU, KMUTT, CMU, KKU, PSU, MU)
 *
 * Scripts use `window.shiguangBridgePromise` & `window.shiguangBridge` so they work identically
 * across Android (`AndroidWebHost`) and iOS (`IosWebHost`) without remote Gitee/GitHub fetches.
 */
object ThaiEduPresets {

    const val RESOURCE_FOLDER = "thai_presets"
    const val SCRIPT_SGS = "thai_sgs_scraper.js"
    const val SCRIPT_REG = "thai_reg_scraper.js"

    val schools: List<SchoolData> = listOf(
        presetSchool(
            id = "th_sgs_obec",
            name = "SGS โรงเรียนมัธยม (สพฐ. / OBEC Secondary)",
            initial = "S",
            adapterId = "th_sgs_student",
            adapterName = "SGS ตารางเรียนนักเรียน (Auto Scraper)",
            category = AdapterData.CATEGORY_GENERAL_TOOL,
            assetJsPath = SCRIPT_SGS,
            importUrl = "https://sgs6.bopp-obec.info/sgss/Security/SignIn.aspx",
            description = "ล็อกอินระบบ SGS แล้วเปิดหน้าตารางเรียน จากนั้นกดนำเข้าด้านล่าง",
        ),
        presetSchool(
            id = "th_reg_universal",
            name = "Thai University Reg (ระบบทะเบียนมหาวิทยาลัยทั่วไป)",
            initial = "T",
            adapterId = "th_reg_auto",
            adapterName = "Reg Universal Auto-Detect (Vision/AVS/Table)",
            category = AdapterData.CATEGORY_BACHELOR,
            assetJsPath = SCRIPT_REG,
            importUrl = "https://reg.cmu.ac.th",
            description = "เปิดหน้าตารางเรียน/ผลลงทะเบียนของมหาวิทยาลัยไทยใดก็ได้ แล้วกดปุ่มนำเข้า",
        ),
        presetSchool(
            id = "th_chula",
            name = "จุฬาลงกรณ์มหาวิทยาลัย (Chulalongkorn / Reg Chula)",
            initial = "C",
            adapterId = "th_cu_reg",
            adapterName = "Reg Chula Timetable Scraper",
            category = AdapterData.CATEGORY_BACHELOR,
            assetJsPath = SCRIPT_REG,
            importUrl = "https://www2.reg.chula.ac.th",
            description = "ล็อกอิน Reg Chula แล้วเปิดตารางเรียนประจำภาค จากนั้นกดนำเข้า",
        ),
        presetSchool(
            id = "th_kasetsart",
            name = "มหาวิทยาลัยเกษตรศาสตร์ (Kasetsart / myKU)",
            initial = "K",
            adapterId = "th_ku_myku",
            adapterName = "myKU Timetable Scraper",
            category = AdapterData.CATEGORY_BACHELOR,
            assetJsPath = SCRIPT_REG,
            importUrl = "https://my.ku.th",
            description = "ล็อกอิน myKU แล้วเปิดหน้าตารางเรียนนิสิต จากนั้นกดนำเข้า",
        ),
        presetSchool(
            id = "th_thammasat",
            name = "มหาวิทยาลัยธรรมศาสตร์ (Thammasat / TU Reg)",
            initial = "T",
            adapterId = "th_tu_reg",
            adapterName = "TU Reg Timetable Scraper",
            category = AdapterData.CATEGORY_BACHELOR,
            assetJsPath = SCRIPT_REG,
            importUrl = "https://reg.tu.ac.th",
            description = "ล็อกอิน TU Reg แล้วเปิดหน้าตารางเรียนรายสัปดาห์ จากนั้นกดนำเข้า",
        ),
        presetSchool(
            id = "th_kmutt",
            name = "มจธ. บางมด (KMUTT / NewAcis)",
            initial = "K",
            adapterId = "th_kmutt_sinfo",
            adapterName = "KMUTT Sinfo Timetable Scraper",
            category = AdapterData.CATEGORY_BACHELOR,
            assetJsPath = SCRIPT_REG,
            importUrl = "https://sinfo.kmutt.ac.th",
            description = "ล็อกอินระบบ NewAcis / Sinfo แล้วเปิดหน้าตารางเรียน จากนั้นกดนำเข้า",
        ),
        presetSchool(
            id = "th_cmu",
            name = "มหาวิทยาลัยเชียงใหม่ (Chiang Mai / Reg CMU)",
            initial = "C",
            adapterId = "th_cmu_reg",
            adapterName = "CMU Reg Timetable Scraper",
            category = AdapterData.CATEGORY_BACHELOR,
            assetJsPath = SCRIPT_REG,
            importUrl = "https://reg.cmu.ac.th",
            description = "ล็อกอินระบบทะเบียน CMU แล้วเปิดหน้าตารางเรียน จากนั้นกดนำเข้า",
        ),
        presetSchool(
            id = "th_kku",
            name = "มหาวิทยาลัยขอนแก่น (Khon Kaen / Reg KKU)",
            initial = "K",
            adapterId = "th_kku_reg",
            adapterName = "KKU Reg Timetable Scraper",
            category = AdapterData.CATEGORY_BACHELOR,
            assetJsPath = SCRIPT_REG,
            importUrl = "https://reg.kku.ac.th",
            description = "ล็อกอินระบบทะเบียน KKU แล้วเปิดตารางเรียน จากนั้นกดนำเข้า",
        ),
        presetSchool(
            id = "th_psu",
            name = "มหาวิทยาลัยสงขลานครินทร์ (PSU / SIS)",
            initial = "P",
            adapterId = "th_psu_sis",
            adapterName = "PSU SIS Timetable Scraper",
            category = AdapterData.CATEGORY_BACHELOR,
            assetJsPath = SCRIPT_REG,
            importUrl = "https://sis.psu.ac.th",
            description = "ล็อกอิน SIS PSU แล้วเปิดหน้าตารางเรียน จากนั้นกดนำเข้า",
        ),
        presetSchool(
            id = "th_mahidol",
            name = "มหาวิทยาลัยมหิดล (Mahidol / MU Student)",
            initial = "M",
            adapterId = "th_mu_student",
            adapterName = "MU Student Timetable Scraper",
            category = AdapterData.CATEGORY_BACHELOR,
            assetJsPath = SCRIPT_REG,
            importUrl = "https://mustudent.mahidol.ac.th",
            description = "ล็อกอินระบบนักศึกษา MU แล้วเปิดตารางเรียน จากนั้นกดนำเข้า",
        ),
    )

    fun scriptFor(assetJsPath: String): String? = when (assetJsPath) {
        SCRIPT_SGS -> SGS_SCRAPER_JS
        SCRIPT_REG -> REG_SCRAPER_JS
        else -> null
    }

    private fun presetSchool(
        id: String,
        name: String,
        initial: String,
        adapterId: String,
        adapterName: String,
        category: Int,
        assetJsPath: String,
        importUrl: String,
        description: String,
    ): SchoolData = SchoolData(
        id = id,
        name = name,
        initial = initial,
        resourceFolder = RESOURCE_FOLDER,
        adapters = listOf(
            AdapterData(
                adapterId = adapterId,
                adapterName = adapterName,
                category = category,
                assetJsPath = assetJsPath,
                importUrl = importUrl,
                description = description,
                maintainer = "Nexio TH",
                source = AdapterData.SOURCE_THAI_PRESET,
            ),
        ),
    )

    private const val SHARED_THAI_SCRAPER_CORE = """
function collectDocs(rootDoc) {
  const docs = [rootDoc];
  const queue = [rootDoc];
  while (queue.length > 0) {
    const doc = queue.shift();
    try {
      const frames = doc.querySelectorAll('iframe, frame');
      for (let i = 0; i < frames.length; i++) {
        try {
          const child = frames[i].contentDocument || (frames[i].contentWindow && frames[i].contentWindow.document);
          if (child && docs.indexOf(child) === -1) {
            docs.push(child);
            queue.push(child);
          }
        } catch (_) {}
      }
    } catch (_) {}
  }
  return docs;
}

function norm(text) {
  return String(text || '').replace(/\u00a0/g, ' ').replace(/\s+/g, ' ').trim();
}

function parseThaiDay(text) {
  const s = norm(text).toLowerCase();
  if (!s) return -1;
  if (/พฤหัสบดี|พฤหัส|(^|\s)พฤ\.?(\s|$)|thursday|\bthu\b|\bth\b/.test(s)) return 4;
  if (/จันทร์|(^|\s)จ\.?(\s|$)|monday|\bmon\b|\bmo\b/.test(s)) return 1;
  if (/อังคาร|(^|\s)อ\.?(\s|$)|tuesday|\btue\b|\btu\b/.test(s)) return 2;
  if (/พุธ|(^|\s)พ\.?(\s|$)|wednesday|\bwed\b|\bwe\b/.test(s)) return 3;
  if (/ศุกร์|(^|\s)ศ\.?(\s|$)|friday|\bfri\b|\bfr\b/.test(s)) return 5;
  if (/เสาร์|(^|\s)ส\.?(\s|$)|saturday|\bsat\b|\bsa\b/.test(s)) return 6;
  if (/อาทิตย์|(^|\s)อา\.?(\s|$)|sunday|\bsun\b|\bsu\b/.test(s)) return 7;
  return -1;
}

function pad2(n) {
  const v = parseInt(n, 10);
  return (v < 10 ? '0' : '') + v;
}

function parseTimeRange(text) {
  const m = norm(text).match(/(\d{1,2})[:.](\d{2})\s*(?:-|–|ถึง|to|~)\s*(\d{1,2})[:.](\d{2})/i);
  if (!m) return null;
  const h1 = parseInt(m[1], 10), m1 = parseInt(m[2], 10);
  const h2 = parseInt(m[3], 10), m2 = parseInt(m[4], 10);
  if (h1 > 23 || h2 > 23 || m1 > 59 || m2 > 59) return null;
  const start = pad2(h1) + ':' + pad2(m1);
  const end = pad2(h2) + ':' + pad2(m2);
  if (end <= start) return null;
  return { start: start, end: end };
}

function extractGridFromTable(table, defaultWeeks, mode) {
  const rows = Array.from(table.querySelectorAll('tr'));
  if (rows.length < 2) return [];
  const headerCells = Array.from(rows[0].querySelectorAll('th, td'));
  const colTimes = [];
  for (let c = 0; c < headerCells.length; c++) {
    const txt = norm(headerCells[c].innerText || headerCells[c].textContent);
    const tr = parseTimeRange(txt);
    const pMatch = txt.match(/(?:คาบ(?:ที่)?|period)\s*(\d{1,2})/i) || (/^\d{1,2}$/.test(txt) ? [txt, txt] : null);
    colTimes.push({
      time: tr,
      section: pMatch ? parseInt(pMatch[1], 10) : -1,
      raw: txt
    });
  }
  const hasAnyTimeHeader = colTimes.some((x) => x.time || x.section > 0);
  if (!hasAnyTimeHeader) return [];

  const found = [];
  for (let r = 1; r < rows.length; r++) {
    const cells = Array.from(rows[r].querySelectorAll('th, td'));
    if (cells.length < 2) continue;
    const day = parseThaiDay(cells[0].innerText || cells[0].textContent);
    if (day < 1 || day > 7) continue;

    let colCursor = 1;
    for (let i = 1; i < cells.length; i++) {
      const cell = cells[i];
      const span = Math.max(1, parseInt(cell.getAttribute('colspan') || '1', 10));
      const rawHtml = cell.innerHTML || '';
      const rawText = norm(rawHtml.replace(/<br\s*\/?>/gi, '\n').replace(/<[^>]+>/g, ' '));
      const lines = rawHtml
        .replace(/<br\s*\/?>/gi, '\n')
        .replace(/<\/(?:p|div|li|span)>/gi, '\n')
        .replace(/<[^>]+>/g, ' ')
        .split('\n')
        .map(norm)
        .filter(Boolean);

      if (rawText && !/^[-—–\s]+$/.test(rawText)) {
        const firstHeader = colTimes[colCursor];
        const lastHeader = colTimes[Math.min(colTimes.length - 1, colCursor + span - 1)];
        const cellTime = parseTimeRange(rawText);
        const startClock = cellTime ? cellTime.start : (firstHeader && firstHeader.time ? firstHeader.time.start : null);
        const endClock = cellTime ? cellTime.end : (lastHeader && lastHeader.time ? lastHeader.time.end : null);

        let name = lines[0] || rawText;
        let room = '';
        let teacher = '';
        for (let k = 1; k < lines.length; k++) {
          const line = lines[k];
          if (/ห้อง|อาคาร|ตึก|room|bldg|lab/i.test(line)) room = room ? (room + ' ' + line) : line;
          else if (/อ\.|อาจารย์|ครู|ผศ\.|รศ\.|ศ\.|ดร\.|aj\.|prof\.|dr\./i.test(line)) teacher = line;
          else if (!room && lines.length >= 2 && k === 1 && !parseTimeRange(line)) room = line;
        }
        if (name && name.length >= 2) {
          if (startClock && endClock) {
            found.push({
              name: name,
              teacher: teacher,
              position: room,
              day: day,
              startSection: 1,
              endSection: 1,
              isCustomTime: true,
              customStartTime: startClock,
              customEndTime: endClock,
              weeks: defaultWeeks
            });
          } else if (firstHeader && firstHeader.section > 0) {
            const s1 = firstHeader.section;
            const s2 = (lastHeader && lastHeader.section >= s1) ? lastHeader.section : (s1 + span - 1);
            found.push({
              name: name,
              teacher: teacher,
              position: room,
              day: day,
              startSection: s1,
              endSection: s2,
              isCustomTime: false,
              weeks: defaultWeeks
            });
          }
        }
      }
      colCursor += span;
    }
  }
  return found;
}

function extractRowBasedFromTable(table, defaultWeeks) {
  const rows = Array.from(table.querySelectorAll('tr'));
  const found = [];
  for (let r = 0; r < rows.length; r++) {
    const cells = Array.from(rows[r].querySelectorAll('td, th')).map((c) => norm(c.innerText || c.textContent));
    if (cells.length < 2) continue;
    const joined = cells.join(' | ');
    const timeMatches = joined.match(/\d{1,2}[:.]\d{2}\s*(?:-|–|ถึง|to|~)\s*\d{1,2}[:.]\d{2}/gi) || [];
    if (timeMatches.length === 0) continue;

    // Look for course code/title in early columns
    let courseName = '';
    for (let c = 0; c < cells.length; c++) {
      const val = cells[c];
      if (!val || /^\d+$/.test(val) || parseTimeRange(val) || parseThaiDay(val) > 0) continue;
      if (val.length >= 3) {
        courseName = val;
        if (c + 1 < cells.length && /^\d{5,9}$/.test(val) && cells[c + 1].length >= 3) {
          courseName = val + ' ' + cells[c + 1];
        }
        break;
      }
    }
    if (!courseName) continue;

    for (let c = 0; c < cells.length; c++) {
      const tr = parseTimeRange(cells[c]);
      if (!tr) continue;
      const day = parseThaiDay(cells[c]) > 0 ? parseThaiDay(cells[c]) :
        (c > 0 && parseThaiDay(cells[c - 1]) > 0 ? parseThaiDay(cells[c - 1]) : parseThaiDay(joined));
      if (day < 1 || day > 7) continue;
      const room = (c + 1 < cells.length && !parseTimeRange(cells[c + 1]) && parseThaiDay(cells[c + 1]) < 0)
        ? cells[c + 1] : '';
      found.push({
        name: courseName,
        teacher: '',
        position: room,
        day: day,
        startSection: 1,
        endSection: 1,
        isCustomTime: true,
        customStartTime: tr.start,
        customEndTime: tr.end,
        weeks: defaultWeeks
      });
    }
  }
  return found;
}

function dedupeCourses(list) {
  const seen = Object.create(null);
  const out = [];
  for (let i = 0; i < list.length; i++) {
    const c = list[i];
    const key = [c.name, c.day, c.isCustomTime ? c.customStartTime : c.startSection, c.isCustomTime ? c.customEndTime : c.endSection].join('|');
    if (!seen[key]) {
      seen[key] = true;
      out.push(c);
    }
  }
  return out;
}
"""

    private const val SGS_SCRAPER_JS = """
(async function () {
  $SHARED_THAI_SCRAPER_CORE
  const bridgeP = window.shiguangBridgePromise;
  const bridge = window.shiguangBridge;
  if (!bridgeP || !bridge) {
    alert('ไม่พบ Nexio Bridge');
    return;
  }
  const weeks = [];
  for (let w = 1; w <= 20; w++) weeks.push(w);
  const docs = collectDocs(document);
  let courses = [];
  for (const d of docs) {
    const tables = Array.from(d.querySelectorAll('table'));
    for (const t of tables) {
      courses = courses.concat(extractGridFromTable(t, weeks, 'sgs'));
    }
    if (courses.length === 0) {
      for (const t of tables) {
        courses = courses.concat(extractRowBasedFromTable(t, weeks));
      }
    }
  }
  courses = dedupeCourses(courses);
  if (courses.length === 0) {
    await bridgeP.showAlert(
      'ยังไม่พบตารางเรียนในหน้านี้',
      'กรุณาล็อกอินเข้าสู่ระบบ SGS แล้วเปิดเมนู \"ตารางเรียน\" ให้ตารางแสดงบนหน้าจอก่อนกดปุ่มนำเข้าอีกครั้ง',
      'ตกลง'
    );
    return;
  }
  await bridgeP.saveCourseConfig(JSON.stringify({
    semesterTotalWeeks: 20,
    firstDayOfWeek: 1,
    defaultClassDuration: 50,
    defaultBreakDuration: 0
  }));
  await bridgeP.saveImportedCourses(JSON.stringify(courses));
  bridge.notifyTaskCompletion();
})();
"""

    private const val REG_SCRAPER_JS = """
(async function () {
  $SHARED_THAI_SCRAPER_CORE
  const bridgeP = window.shiguangBridgePromise;
  const bridge = window.shiguangBridge;
  if (!bridgeP || !bridge) {
    alert('ไม่พบ Nexio Bridge');
    return;
  }
  const weeks = [];
  for (let w = 1; w <= 16; w++) weeks.push(w);
  const docs = collectDocs(document);
  let courses = [];
  for (const d of docs) {
    const tables = Array.from(d.querySelectorAll('table'));
    for (const t of tables) {
      courses = courses.concat(extractGridFromTable(t, weeks, 'reg'));
    }
    if (courses.length === 0) {
      for (const t of tables) {
        courses = courses.concat(extractRowBasedFromTable(t, weeks));
      }
    }
  }
  courses = dedupeCourses(courses);
  if (courses.length === 0) {
    await bridgeP.showAlert(
      'ยังไม่พบตารางเรียนในหน้านี้',
      'กรุณาล็อกอินเข้าสู่ระบบ Reg ของมหาวิทยาลัย แล้วเปิดหน้า \"ตารางเรียน / ผลลงทะเบียน\" ให้แสดงรายวิชาและวัน-เวลาเรียนบนหน้าจอก่อนกดนำเข้า',
      'ตกลง'
    );
    return;
  }
  await bridgeP.saveCourseConfig(JSON.stringify({
    semesterTotalWeeks: 16,
    firstDayOfWeek: 1,
    defaultClassDuration: 50,
    defaultBreakDuration: 10
  }));
  await bridgeP.saveImportedCourses(JSON.stringify(courses));
  bridge.notifyTaskCompletion();
})();
"""
}
