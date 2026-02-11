package defpackage;

import com.android.vcard.VCardConstants;
import java.security.InvalidParameterException;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: PG */
/* loaded from: classes4.dex */
public abstract class dwwm {
    private static final String a = "dwwm";

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static dwwi g() {
        dwve dwveVar = new dwve();
        dwveVar.e(0);
        dwveVar.f(0);
        dwveVar.d(0);
        dwveVar.c(0);
        dwveVar.g(false);
        return dwveVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0594 A[Catch: JSONException -> 0x05b5, LOOP:4: B:306:0x0437->B:221:0x0594, LOOP_END, TryCatch #13 {JSONException -> 0x05b5, blocks: (B:217:0x0589, B:218:0x058b, B:220:0x0591, B:221:0x0594, B:216:0x0584, B:222:0x05a3), top: B:300:0x0591 }] */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0621 A[Catch: JSONException -> 0x0649, TRY_LEAVE, TryCatch #26 {JSONException -> 0x0649, blocks: (B:116:0x0323, B:117:0x032a, B:119:0x0330, B:250:0x0611, B:251:0x0618, B:253:0x061e, B:254:0x0621, B:244:0x05fc), top: B:324:0x0323, outer: #22 }] */
    /* JADX WARN: Removed duplicated region for block: B:278:0x03d1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:300:0x0591 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:302:0x05d9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:329:0x0280 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:332:0x061e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:335:0x05e0 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:340:0x03d8 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x022f A[Catch: JSONException -> 0x026a, TryCatch #20 {JSONException -> 0x026a, blocks: (B:70:0x01e6, B:72:0x01f3, B:73:0x01fa, B:75:0x0200, B:77:0x020e, B:78:0x0218, B:79:0x0221, B:81:0x022f, B:83:0x0234), top: B:313:0x01e6 }] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0234 A[Catch: JSONException -> 0x026a, TRY_LEAVE, TryCatch #20 {JSONException -> 0x026a, blocks: (B:70:0x01e6, B:72:0x01f3, B:73:0x01fa, B:75:0x0200, B:77:0x020e, B:78:0x0218, B:79:0x0221, B:81:0x022f, B:83:0x0234), top: B:313:0x01e6 }] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0283 A[Catch: JSONException -> 0x02b8, LOOP:1: B:65:0x01d6->B:93:0x0283, LOOP_END, TryCatch #17 {JSONException -> 0x02b8, blocks: (B:64:0x01c3, B:65:0x01d6, B:67:0x01dc, B:90:0x027a, B:92:0x0280, B:93:0x0283, B:89:0x0271, B:94:0x0292, B:96:0x02a8, B:97:0x02af), top: B:308:0x01c3, outer: #22 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ejwi i(JSONObject jSONObject) {
        ejwi ejwiVarJ;
        String str;
        String str2;
        String str3;
        String str4;
        ejwi ejwiVarJ2;
        int i;
        ejwi ejwiVarJ3;
        int iOrdinal;
        JSONArray jSONArray;
        ejwi ejwiVarJ4;
        JSONArray jSONArray2;
        int i2;
        ejwi ejwiVarJ5;
        ejwi ejwiVarJ6;
        ejwi ejwiVarJ7;
        ejwi ejwiVarJ8;
        String str5;
        JSONArray jSONArray3;
        ejwi ejwiVarJ9;
        dwrg dwrgVarI;
        ejwi ejwiVarI;
        ejwi ejwiVarJ10;
        ejwi ejwiVarJ11;
        ejwi ejwiVarJ12;
        String str6 = "FORMATTED_TEXT_SPANS";
        String str7 = "LINE_STYLE";
        String str8 = "A11Y_TEXT";
        String str9 = "PREDEFINED_STYLE";
        String str10 = "SKIP_LEADING_NEWLINE";
        try {
            dwwi dwwiVarG = g();
            final int i3 = jSONObject.getInt(VCardConstants.PARAM_TYPE);
            dwwl dwwlVar = (dwwl) ekeh.e(dwwl.values()).a(new ejwm() { // from class: dwwk
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.ejwm
                public final boolean a(Object obj) {
                    return ((dwwl) obj).j == i3;
                }
            }).f();
            if (dwwlVar == null) {
                throw new InvalidParameterException("Invalid ElementType.");
            }
            int iOrdinal2 = dwwlVar.ordinal();
            if (iOrdinal2 != 0) {
                switch (iOrdinal2) {
                    case 2:
                        JSONObject jSONObject2 = jSONObject.getJSONObject("STATUS_BADGE");
                        dwva dwvaVar = new dwva();
                        try {
                            dwvaVar.c(jSONObject2.getString("TEXT"));
                            dwvaVar.b(jSONObject2.getInt("BACKGROUND_COLOR"));
                            dwvaVar.d(jSONObject2.getInt("TEXT_COLOR"));
                            ejwiVarJ7 = ejwi.j(dwvaVar.a());
                        } catch (JSONException e) {
                            dvhv.d("STATUS_BADGE", "Failed to get StatusBadge from JSONObject.", e);
                            ejwiVarJ7 = ejud.a;
                        }
                        if (!ejwiVarJ7.g()) {
                            return ejud.a;
                        }
                        dwwiVarG.o((dwwd) ejwiVarJ7.c());
                        break;
                    case 3:
                        JSONObject jSONObject3 = jSONObject.getJSONObject("RICH_CARD_BUTTONS");
                        String str11 = dwri.d;
                        try {
                            dwnz dwnzVar = new dwnz();
                            JSONArray jSONArray4 = jSONObject3.getJSONArray("BUTTONS");
                            int i4 = ekgb.d;
                            ekfw ekfwVar = new ekfw();
                            int i5 = 0;
                            while (true) {
                                if (i5 < jSONArray4.length()) {
                                    JSONObject jSONObject4 = jSONArray4.getJSONObject(i5);
                                    try {
                                        dwrgVarI = dwrh.i();
                                        jSONArray3 = jSONArray4;
                                        try {
                                            dwrgVarI.g(jSONObject4.getString("TEXT"));
                                            if (jSONObject4.has(str8)) {
                                                dwrgVarI.b(jSONObject4.getString(str8));
                                            }
                                        } catch (JSONException unused) {
                                            str5 = str8;
                                        }
                                    } catch (JSONException unused2) {
                                        str5 = str8;
                                        jSONArray3 = jSONArray4;
                                    }
                                    if (jSONObject4.has("LIGHTER_ICON")) {
                                        ejwi ejwiVarH = dwqf.h(jSONObject4.getJSONObject("LIGHTER_ICON"));
                                        if (ejwiVarH.g()) {
                                            dwrgVarI.f((dwqf) ejwiVarH.c());
                                            ejwiVarI = dwjr.i(jSONObject4.getJSONObject("ACTION"));
                                            if (ejwiVarI.g()) {
                                                ejwiVarJ9 = ejud.a;
                                                str5 = str8;
                                                if (ejwiVarJ9.g()) {
                                                }
                                            } else {
                                                str5 = str8;
                                                try {
                                                    ((dwob) dwrgVarI).a = (dwjr) ejwiVarI.c();
                                                    dwrgVarI.h(jSONObject4.getInt("TEXT_COLOR"));
                                                    dwrgVarI.c(jSONObject4.getInt("BACKGROUND_COLOR"));
                                                    dwrgVarI.d(jSONObject4.getInt("BORDER_COLOR"));
                                                    dwrgVarI.e(jSONObject4.getBoolean("ENABLED"));
                                                    ejwiVarJ9 = ejwi.j(dwrgVarI.a());
                                                } catch (JSONException unused3) {
                                                    dvhv.c(dwri.d, "failed to convert JSONObject to RichCardButton");
                                                    ejwiVarJ9 = ejud.a;
                                                    if (ejwiVarJ9.g()) {
                                                    }
                                                }
                                                if (ejwiVarJ9.g()) {
                                                }
                                            }
                                        } else {
                                            dvhv.c(dwri.d, "failed to convert JSONObject to LighterIcon");
                                            ejwiVarJ9 = ejud.a;
                                            str5 = str8;
                                            if (ejwiVarJ9.g()) {
                                                ejwiVarJ8 = ejud.a;
                                            } else {
                                                ekfwVar.h(ejwiVarJ9.c());
                                                i5++;
                                                jSONArray4 = jSONArray3;
                                                str8 = str5;
                                            }
                                        }
                                    } else {
                                        ejwiVarI = dwjr.i(jSONObject4.getJSONObject("ACTION"));
                                        if (ejwiVarI.g()) {
                                        }
                                    }
                                } else {
                                    dwnzVar.b(ekfwVar.g());
                                    dwnzVar.d(jSONObject3.getInt("ORIENTATION"));
                                    if (jSONObject3.has("HORIZONTAL_ALIGNMENT")) {
                                        dwnzVar.c(jSONObject3.getInt("HORIZONTAL_ALIGNMENT"));
                                    }
                                    ejwiVarJ8 = ejwi.j(dwnzVar.a());
                                }
                            }
                        } catch (JSONException unused4) {
                            dvhv.c(dwri.d, "failed to convert JSONObject to RichCardButtons");
                            ejwiVarJ8 = ejud.a;
                        }
                        if (!ejwiVarJ8.g()) {
                            return ejud.a;
                        }
                        dwwiVarG.m((dwri) ejwiVarJ8.c());
                        break;
                    case 4:
                        JSONObject jSONObject5 = jSONObject.getJSONObject("HORIZONTAL_LINE");
                        dwuq dwuqVar = new dwuq();
                        try {
                            dwuqVar.b(jSONObject5.getInt("LINE_COLOR"));
                            dwuqVar.c((float) jSONObject5.getDouble("LINE_WIDTH"));
                            ejwiVarJ10 = ejwi.j(dwuqVar.a());
                        } catch (JSONException e2) {
                            dvhv.d("HORIZONTAL_LINE", "Failed to get Horizontal line from JSONObject.", e2);
                            ejwiVarJ10 = ejud.a;
                        }
                        if (!ejwiVarJ10.g()) {
                            return ejud.a;
                        }
                        dwwiVarG.j((dwvn) ejwiVarJ10.c());
                        break;
                    case 5:
                        JSONObject jSONObject6 = jSONObject.getJSONObject("HORIZONTAL_LAYOUT_BUTTONS");
                        int i6 = ekgb.d;
                        ekfw ekfwVar2 = new ekfw();
                        try {
                            JSONArray jSONArray5 = jSONObject6.getJSONArray("VERTICAL_LAYOUT_BUTTONS");
                            int i7 = 0;
                            while (true) {
                                if (i7 < jSONArray5.length()) {
                                    JSONObject jSONObject7 = jSONArray5.getJSONObject(i7);
                                    dwuo dwuoVar = new dwuo();
                                    try {
                                        dwuoVar.b(jSONObject7.getString("DISPLAY_TEXT"));
                                        ejwi ejwiVarH2 = dwqf.h(jSONObject7.getJSONObject("LIGHTER_ICON"));
                                        if (ejwiVarH2.g()) {
                                            dwuoVar.a = (dwqf) ejwiVarH2.c();
                                            ejwi ejwiVarI2 = dwjr.i(jSONObject7.getJSONObject("ACTION"));
                                            if (ejwiVarI2.g()) {
                                                dwuoVar.b = (dwjr) ejwiVarI2.c();
                                                dwuoVar.c(dvhy.k(jSONObject7.getString("ICON")));
                                                ejwiVarJ12 = ejwi.j(dwuoVar.a());
                                            } else {
                                                dvhv.c("HorizontalButton", "Failed to get action from JSONObject in horizontal layout button.");
                                                ejwiVarJ12 = ejud.a;
                                            }
                                        } else {
                                            dvhv.c("HorizontalButton", "Failed to get Lighter Icon from JSONObject in horizontal layout button.");
                                            ejwiVarJ12 = ejud.a;
                                        }
                                    } catch (JSONException e3) {
                                        dvhv.d("HorizontalButton", "Failed to get vertical layout button from JSONObject in horizontal layout button.", e3);
                                        ejwiVarJ12 = ejud.a;
                                    }
                                    if (ejwiVarJ12.g()) {
                                        ekfwVar2.h(ejwiVarJ12.c());
                                        i7++;
                                    } else {
                                        dvhv.c("HorizontalButton", "Failed to get Vertical layout button from JSONObject in Horizontal layout button.");
                                        ejwiVarJ11 = ejud.a;
                                    }
                                } else {
                                    dwum dwumVar = new dwum();
                                    dwumVar.b(ekfwVar2.g());
                                    ejwiVarJ11 = ejwi.j(dwumVar.a());
                                }
                            }
                        } catch (JSONException unused5) {
                            dvhv.c("HorizontalButton", "Failed to get Horizontal layout button from JSONObject.");
                            ejwiVarJ11 = ejud.a;
                        }
                        if (!ejwiVarJ11.g()) {
                            return ejud.a;
                        }
                        dwwiVarG.i((dwvl) ejwiVarJ11.c());
                        break;
                    case 6:
                        ejwi ejwiVarH3 = dwvp.h(jSONObject.getJSONObject("IMAGE_ELEMENT"));
                        if (!ejwiVarH3.g()) {
                            return ejud.a;
                        }
                        dwwiVarG.k((dwvp) ejwiVarH3.c());
                        break;
                    case 7:
                        dwwiVarG.h();
                        break;
                    case 8:
                        if (!fbfm.n()) {
                            dvhv.c(a, "Cannot convert media element to JSONObject, please enable direct-download flag.");
                            return ejud.a;
                        }
                        ejwi ejwiVarH4 = dwvr.h(jSONObject.getJSONObject("MEDIA_ELEMENT"));
                        if (!ejwiVarH4.g()) {
                            return ejud.a;
                        }
                        dwwiVarG.l((dwvr) ejwiVarH4.c());
                        break;
                    default:
                        dvhv.c(a, a.J(dwwlVar, "Failed to convert JSONObject to UiElement, unimplemented type: "));
                        return ejud.a;
                }
            } else {
                JSONObject jSONObject8 = jSONObject.getJSONObject("RICH_TEXT");
                int i8 = ekgb.d;
                ekfw ekfwVar3 = new ekfw();
                try {
                    JSONArray jSONArray6 = jSONObject8.getJSONArray("FORMATTED_LINES");
                    int i9 = 0;
                    while (true) {
                        if (i9 < jSONArray6.length()) {
                            JSONObject jSONObject9 = jSONArray6.getJSONObject(i9);
                            dwix dwixVar = new dwix();
                            try {
                                dwixVar.e(jSONObject9.getString("RAW_TEXT"));
                                if (jSONObject9.has(str10)) {
                                    dwixVar.f(jSONObject9.getBoolean(str10));
                                }
                                if (jSONObject9.has(str9)) {
                                    dwixVar.d(dwru.a(jSONObject9.getInt(str9)));
                                }
                                if (jSONObject9.has(str7)) {
                                    try {
                                        ekfw ekfwVar4 = new ekfw();
                                        JSONArray jSONArray7 = jSONObject9.getJSONArray(str7);
                                        str2 = str7;
                                        int i10 = 0;
                                        while (i10 < jSONArray7.length()) {
                                            try {
                                                JSONObject jSONObject10 = jSONArray7.getJSONObject(i10);
                                                try {
                                                    i = i10;
                                                    try {
                                                        iOrdinal = dwrs.a(jSONObject10.getInt(VCardConstants.PARAM_TYPE)).ordinal();
                                                    } catch (JSONException e4) {
                                                        e = e4;
                                                        str3 = str9;
                                                        dvhv.d("RICH_TEXT", "Failed to get LineStyle from JSONObject.", e);
                                                        ejwiVarJ3 = ejud.a;
                                                        if (!ejwiVarJ3.g()) {
                                                        }
                                                        i10 = i + 1;
                                                        str9 = str3;
                                                    }
                                                } catch (JSONException e5) {
                                                    e = e5;
                                                    i = i10;
                                                }
                                                if (iOrdinal != 0) {
                                                    str3 = str9;
                                                    if (iOrdinal != 1) {
                                                        if (iOrdinal != 2) {
                                                            throw new RuntimeException(null, null);
                                                        }
                                                        try {
                                                            ejwiVarJ3 = ejwi.j(dwli.a);
                                                        } catch (JSONException e6) {
                                                            e = e6;
                                                        }
                                                        e = e6;
                                                        dvhv.d("RICH_TEXT", "Failed to get LineStyle from JSONObject.", e);
                                                        ejwiVarJ3 = ejud.a;
                                                    } else {
                                                        ejwiVarJ3 = ejwi.j(new dwlj(jSONObject10.getInt("INDENTATION")));
                                                    }
                                                } else {
                                                    str3 = str9;
                                                    ejwiVarJ3 = ejwi.j(dwlk.a);
                                                }
                                                if (!ejwiVarJ3.g()) {
                                                    try {
                                                        ekfwVar4.h(ejwiVarJ3.c());
                                                    } catch (JSONException e7) {
                                                        e = e7;
                                                        str = str6;
                                                        str4 = str10;
                                                        dvhv.d("RICH_TEXT", "Failed to get Formatted Line from JSONObject.", e);
                                                        ejwiVarJ2 = ejud.a;
                                                        if (ejwiVarJ2.g()) {
                                                        }
                                                    }
                                                }
                                                i10 = i + 1;
                                                str9 = str3;
                                            } catch (JSONException e8) {
                                                e = e8;
                                                str3 = str9;
                                                str = str6;
                                                str4 = str10;
                                                dvhv.d("RICH_TEXT", "Failed to get Formatted Line from JSONObject.", e);
                                                ejwiVarJ2 = ejud.a;
                                                if (ejwiVarJ2.g()) {
                                                }
                                            }
                                        }
                                        str3 = str9;
                                        dwixVar.c(ekfwVar4.g());
                                    } catch (JSONException e9) {
                                        e = e9;
                                        str2 = str7;
                                    }
                                } else {
                                    str2 = str7;
                                    str3 = str9;
                                }
                                if (jSONObject9.has(str6)) {
                                    ekfw ekfwVar5 = new ekfw();
                                    JSONArray jSONArray8 = jSONObject9.getJSONArray(str6);
                                    int i11 = 0;
                                    while (i11 < jSONArray8.length()) {
                                        JSONObject jSONObject11 = jSONArray8.getJSONObject(i11);
                                        dwiz dwizVar = new dwiz();
                                        try {
                                            dwizVar.c(jSONObject11.getInt("START_INDEX"));
                                            dwizVar.b(jSONObject11.getInt("END_INDEX"));
                                            ekfw ekfwVar6 = new ekfw();
                                            str = str6;
                                            try {
                                                JSONArray jSONArray9 = jSONObject11.getJSONArray("TEXT_STYLE_LIST");
                                                jSONArray = jSONArray8;
                                                int i12 = 0;
                                                while (true) {
                                                    try {
                                                        if (i12 < jSONArray9.length()) {
                                                            JSONObject jSONObject12 = jSONArray9.getJSONObject(i12);
                                                            try {
                                                                jSONArray2 = jSONArray9;
                                                            } catch (JSONException unused6) {
                                                                jSONArray2 = jSONArray9;
                                                            }
                                                            switch (dwrx.a(jSONObject12.getInt(VCardConstants.PARAM_TYPE)).ordinal()) {
                                                                case 0:
                                                                    i2 = i12;
                                                                    str4 = str10;
                                                                    ejwiVarJ5 = ejwi.j(new dwly());
                                                                    break;
                                                                case 1:
                                                                    i2 = i12;
                                                                    str4 = str10;
                                                                    ejwiVarJ5 = ejwi.j(new dwln());
                                                                    break;
                                                                case 2:
                                                                    i2 = i12;
                                                                    str4 = str10;
                                                                    ejwiVarJ5 = ejwi.j(new dwlr());
                                                                    break;
                                                                case 3:
                                                                    i2 = i12;
                                                                    str4 = str10;
                                                                    ejwiVarJ5 = ejwi.j(new dwlx());
                                                                    break;
                                                                case 4:
                                                                    i2 = i12;
                                                                    str4 = str10;
                                                                    ejwiVarJ5 = ejwi.j(new dwlt());
                                                                    break;
                                                                case 5:
                                                                    i2 = i12;
                                                                    str4 = str10;
                                                                    ejwiVarJ5 = ejwi.j(new dwlv());
                                                                    break;
                                                                case 6:
                                                                    i2 = i12;
                                                                    str4 = str10;
                                                                    ejwiVarJ5 = ejwi.j(new dwlu());
                                                                    break;
                                                                case 7:
                                                                    i2 = i12;
                                                                    str4 = str10;
                                                                    ejwiVarJ5 = ejwi.j(new dwlo(jSONObject12.getInt("STYLE")));
                                                                    break;
                                                                case 8:
                                                                    i2 = i12;
                                                                    str4 = str10;
                                                                    ejwiVarJ5 = ejwi.j(new dwlm(jSONObject12.getInt("STYLE")));
                                                                    break;
                                                                case 9:
                                                                    i2 = i12;
                                                                    str4 = str10;
                                                                    ejwiVarJ5 = ejwi.j(new dwls(jSONObject12.getInt("STYLE")));
                                                                    break;
                                                                case 10:
                                                                    i2 = i12;
                                                                    ekfw ekfwVar7 = new ekfw();
                                                                    JSONArray jSONArray10 = jSONObject12.getJSONArray("STYLE");
                                                                    str4 = str10;
                                                                    for (int i13 = 0; i13 < jSONArray10.length(); i13++) {
                                                                        try {
                                                                            ekfwVar7.h(dwrz.a(jSONArray10.getInt(i13)));
                                                                        } catch (JSONException unused7) {
                                                                            dvhv.c("RICH_TEXT", "Failed to get TextStyle from JSONObject");
                                                                            ejwiVarJ5 = ejud.a;
                                                                            if (ejwiVarJ5.g()) {
                                                                            }
                                                                        }
                                                                    }
                                                                    ejwiVarJ5 = ejwi.j(dwma.a(ekfwVar7.g()));
                                                                    break;
                                                                case 11:
                                                                    i2 = i12;
                                                                    ejwiVarJ5 = ejwi.j(new dwlp(jSONObject12.getInt("STYLE")));
                                                                    str4 = str10;
                                                                    break;
                                                                case 12:
                                                                    try {
                                                                        JSONObject jSONObject13 = jSONObject12.getJSONObject("STYLE");
                                                                        dwoi dwoiVar = new dwoi();
                                                                        i2 = i12;
                                                                        try {
                                                                            dwoiVar.b(jSONObject13.getString(VCardConstants.PROPERTY_URL));
                                                                            ejwiVarJ6 = ejwi.j(dwoiVar.a());
                                                                        } catch (JSONException e10) {
                                                                            dvhv.c("RICH_TEXT", "Failed to get LighterHyperLink from JSONObject. ".concat(e10.toString()));
                                                                            ejwiVarJ6 = ejud.a;
                                                                        }
                                                                        if (ejwiVarJ6.g()) {
                                                                            ejwiVarJ5 = ejwi.j(new dwlq((dwrp) ejwiVarJ6.c()));
                                                                        } else {
                                                                            try {
                                                                                ejwiVarJ5 = ejud.a;
                                                                            } catch (JSONException unused8) {
                                                                                str4 = str10;
                                                                                dvhv.c("RICH_TEXT", "Failed to get TextStyle from JSONObject");
                                                                                ejwiVarJ5 = ejud.a;
                                                                                if (ejwiVarJ5.g()) {
                                                                                }
                                                                            }
                                                                        }
                                                                        str4 = str10;
                                                                    } catch (JSONException unused9) {
                                                                        i2 = i12;
                                                                        str4 = str10;
                                                                        dvhv.c("RICH_TEXT", "Failed to get TextStyle from JSONObject");
                                                                        ejwiVarJ5 = ejud.a;
                                                                        if (ejwiVarJ5.g()) {
                                                                        }
                                                                    }
                                                                    break;
                                                                default:
                                                                    i2 = i12;
                                                                    str4 = str10;
                                                                    ejwiVarJ5 = ejud.a;
                                                                    break;
                                                            }
                                                            if (ejwiVarJ5.g()) {
                                                                try {
                                                                    ejwiVarJ4 = ejud.a;
                                                                } catch (JSONException e11) {
                                                                    e = e11;
                                                                    dvhv.c("FormattedTextSpan", "Failed to get FormattedTextSpan from JSONObject. ".concat(e.toString()));
                                                                    ejwiVarJ4 = ejud.a;
                                                                    if (!ejwiVarJ4.g()) {
                                                                    }
                                                                    i11++;
                                                                    str6 = str;
                                                                    jSONArray8 = jSONArray;
                                                                    str10 = str4;
                                                                }
                                                            } else {
                                                                ekfwVar6.h(ejwiVarJ5.c());
                                                                i12 = i2 + 1;
                                                                jSONArray9 = jSONArray2;
                                                                str10 = str4;
                                                            }
                                                        } else {
                                                            str4 = str10;
                                                            dwizVar.d(ekfwVar6.g());
                                                            ejwiVarJ4 = ejwi.j(dwizVar.a());
                                                        }
                                                    } catch (JSONException e12) {
                                                        e = e12;
                                                        str4 = str10;
                                                        dvhv.c("FormattedTextSpan", "Failed to get FormattedTextSpan from JSONObject. ".concat(e.toString()));
                                                        ejwiVarJ4 = ejud.a;
                                                        if (!ejwiVarJ4.g()) {
                                                        }
                                                        i11++;
                                                        str6 = str;
                                                        jSONArray8 = jSONArray;
                                                        str10 = str4;
                                                    }
                                                }
                                            } catch (JSONException e13) {
                                                e = e13;
                                                jSONArray = jSONArray8;
                                                str4 = str10;
                                                dvhv.c("FormattedTextSpan", "Failed to get FormattedTextSpan from JSONObject. ".concat(e.toString()));
                                                ejwiVarJ4 = ejud.a;
                                                if (!ejwiVarJ4.g()) {
                                                }
                                                i11++;
                                                str6 = str;
                                                jSONArray8 = jSONArray;
                                                str10 = str4;
                                            }
                                        } catch (JSONException e14) {
                                            e = e14;
                                            str = str6;
                                        }
                                        if (!ejwiVarJ4.g()) {
                                            try {
                                                ekfwVar5.h(ejwiVarJ4.c());
                                            } catch (JSONException e15) {
                                                e = e15;
                                                dvhv.d("RICH_TEXT", "Failed to get Formatted Line from JSONObject.", e);
                                                ejwiVarJ2 = ejud.a;
                                                if (ejwiVarJ2.g()) {
                                                }
                                            }
                                        }
                                        i11++;
                                        str6 = str;
                                        jSONArray8 = jSONArray;
                                        str10 = str4;
                                    }
                                    str = str6;
                                    str4 = str10;
                                    dwixVar.b(ekfwVar5.g());
                                } else {
                                    str = str6;
                                    str4 = str10;
                                }
                                ejwiVarJ2 = ejwi.j(dwixVar.a());
                            } catch (JSONException e16) {
                                e = e16;
                                str = str6;
                                str2 = str7;
                                str3 = str9;
                            }
                            if (ejwiVarJ2.g()) {
                                ejwiVarJ = ejud.a;
                            } else {
                                ekfwVar3.h(ejwiVarJ2.c());
                                i9++;
                                str7 = str2;
                                str9 = str3;
                                str6 = str;
                                str10 = str4;
                            }
                        } else {
                            dwiv dwivVar = new dwiv();
                            dwivVar.b(ekfwVar3.g());
                            ejwiVarJ = ejwi.j(dwivVar.a());
                        }
                    }
                } catch (JSONException unused10) {
                    dvhv.c("RICH_TEXT", "Failed to get RichText from JSONObject. ");
                    ejwiVarJ = ejud.a;
                }
                if (!ejwiVarJ.g()) {
                    return ejud.a;
                }
                dwwiVarG.n((dwsa) ejwiVarJ.c());
            }
            dwwiVarG.e(jSONObject.getInt("PADDING_START"));
            dwwiVarG.f(jSONObject.getInt("PADDING_TOP"));
            dwwiVarG.d(jSONObject.getInt("PADDING_END"));
            dwwiVarG.c(jSONObject.getInt("PADDING_BOTTOM"));
            dwwiVarG.g(jSONObject.optBoolean("USE_INCOMING_OUTGOING_COLORS", false));
            return ejwi.j(dwwiVarG.a());
        } catch (JSONException e17) {
            dvhv.d(a, "Failed to convert JSONObject to UiElement.", e17);
            return ejud.a;
        }
    }

    public abstract int a();

    public abstract int b();

    public abstract int c();

    public abstract int d();

    public abstract dwwj e();

    public abstract boolean f();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final dwwl h() {
        return e().a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r0v146, resolved type: E */
    /* JADX DEBUG: Multi-variable search result rejected for r0v16, resolved type: E */
    /* JADX DEBUG: Multi-variable search result rejected for r0v38, resolved type: E */
    /* JADX DEBUG: Multi-variable search result rejected for r0v53, resolved type: E */
    /* JADX DEBUG: Multi-variable search result rejected for r0v85, resolved type: E */
    /* JADX DEBUG: Multi-variable search result rejected for r6v16, resolved type: E */
    /* JADX DEBUG: Multi-variable search result rejected for r6v20, resolved type: E */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:147:0x044a. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:136:0x03df A[Catch: JSONException -> 0x056f, TryCatch #15 {JSONException -> 0x056f, blocks: (B:110:0x0324, B:112:0x0337, B:113:0x0344, B:115:0x034e, B:116:0x035f, B:118:0x0369, B:119:0x037c, B:121:0x0382, B:126:0x03ab, B:129:0x03b8, B:131:0x03be, B:132:0x03c8, B:128:0x03b1, B:133:0x03d0, B:134:0x03d5, B:136:0x03df, B:137:0x03f2, B:139:0x03f8, B:122:0x038d, B:125:0x03a2), top: B:248:0x0324, inners: #16 }] */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0505 A[Catch: JSONException -> 0x0524, LOOP:5: B:141:0x0422->B:179:0x0505, LOOP_END, TryCatch #2 {JSONException -> 0x0524, blocks: (B:172:0x04ea, B:176:0x04fc, B:178:0x0502, B:179:0x0505, B:175:0x04f5, B:180:0x0514), top: B:225:0x04ea }] */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0547 A[Catch: JSONException -> 0x0562, LOOP:4: B:137:0x03f2->B:190:0x0547, LOOP_END, TryCatch #1 {JSONException -> 0x0562, blocks: (B:187:0x053e, B:189:0x0544, B:190:0x0547, B:186:0x052d, B:181:0x051f, B:191:0x0556), top: B:223:0x0544 }] */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0564  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0586 A[Catch: JSONException -> 0x05ea, TRY_LEAVE, TryCatch #13 {JSONException -> 0x05ea, blocks: (B:3:0x000f, B:7:0x002f, B:9:0x004b, B:11:0x0051, B:13:0x0063, B:15:0x0066, B:16:0x0071, B:18:0x007b, B:20:0x008d, B:22:0x0090, B:23:0x009b, B:45:0x014b, B:47:0x0151, B:49:0x0154, B:43:0x013f, B:44:0x0144, B:50:0x015f, B:52:0x0180, B:55:0x018d, B:57:0x0193, B:59:0x0196, B:54:0x0186, B:60:0x019f, B:90:0x02a0, B:92:0x02a6, B:94:0x02a9, B:89:0x0297, B:95:0x02b4, B:97:0x02d8, B:100:0x02e5, B:102:0x02eb, B:104:0x02ee, B:99:0x02de, B:213:0x05b8, B:105:0x02f7, B:109:0x0318, B:200:0x057d, B:202:0x0583, B:208:0x05a8, B:210:0x05ae, B:212:0x05b1, B:203:0x0586, B:199:0x0576, B:196:0x056a, B:206:0x059c, B:207:0x05a1, B:205:0x0597, B:24:0x00a8, B:25:0x00b5, B:27:0x00bb, B:38:0x0123, B:40:0x0129, B:41:0x0131, B:35:0x0116, B:37:0x011c, B:42:0x013a, B:28:0x00c6, B:30:0x00dd, B:31:0x00e5, B:33:0x00fa, B:34:0x0102, B:51:0x016c, B:96:0x02c1, B:61:0x01a7, B:62:0x01ba, B:64:0x01c0, B:80:0x025e, B:82:0x0264, B:83:0x0267, B:79:0x0255, B:84:0x0270, B:86:0x0289, B:87:0x0292, B:65:0x01c6, B:67:0x01dc, B:68:0x01e9, B:70:0x01f3, B:72:0x0207, B:73:0x0211, B:74:0x0218, B:76:0x0226, B:77:0x0252), top: B:245:0x000f, inners: #0, #3, #4, #7, #12 }] */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0544 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0264 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0583 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:261:0x0502 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0226 A[Catch: JSONException -> 0x0255, TryCatch #11 {JSONException -> 0x0255, blocks: (B:65:0x01c6, B:67:0x01dc, B:68:0x01e9, B:70:0x01f3, B:72:0x0207, B:73:0x0211, B:74:0x0218, B:76:0x0226, B:77:0x0252), top: B:242:0x01c6, outer: #12 }] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0252 A[Catch: JSONException -> 0x0255, TRY_LEAVE, TryCatch #11 {JSONException -> 0x0255, blocks: (B:65:0x01c6, B:67:0x01dc, B:68:0x01e9, B:70:0x01f3, B:72:0x0207, B:73:0x0211, B:74:0x0218, B:76:0x0226, B:77:0x0252), top: B:242:0x01c6, outer: #12 }] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0267 A[Catch: JSONException -> 0x0297, LOOP:1: B:62:0x01ba->B:83:0x0267, LOOP_END, TryCatch #12 {JSONException -> 0x0297, blocks: (B:61:0x01a7, B:62:0x01ba, B:64:0x01c0, B:80:0x025e, B:82:0x0264, B:83:0x0267, B:79:0x0255, B:84:0x0270, B:86:0x0289, B:87:0x0292, B:65:0x01c6, B:67:0x01dc, B:68:0x01e9, B:70:0x01f3, B:72:0x0207, B:73:0x0211, B:74:0x0218, B:76:0x0226, B:77:0x0252), top: B:244:0x01a7, outer: #13, inners: #11 }] */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ejwi j() {
        ejwi ejwiVarJ;
        String str;
        ekgb ekgbVar;
        int i;
        ejwi ejwiVarJ2;
        ejwi ejwiVarJ3;
        ejwi ejwiVarJ4;
        JSONObject jSONObject;
        ejwi ejwiVarJ5;
        ejwi ejwiVarJ6;
        ejwi ejwiVarJ7;
        ejwi ejwiVarJ8;
        ejwi ejwiVarJ9;
        JSONObject jSONObject2;
        ejwi ejwiVarK;
        ejwi ejwiVarJ10;
        ejwi ejwiVarJ11;
        ejwi ejwiVarJ12;
        String str2 = VCardConstants.PARAM_TYPE;
        JSONObject jSONObject3 = new JSONObject();
        try {
            jSONObject3.put(VCardConstants.PARAM_TYPE, h().j);
            int iOrdinal = h().ordinal();
            if (iOrdinal != 0) {
                switch (iOrdinal) {
                    case 2:
                        dwwd dwwdVarH = e().h();
                        JSONObject jSONObject4 = new JSONObject();
                        try {
                            jSONObject4.put("TEXT", ((dwvb) dwwdVarH).a);
                            jSONObject4.put("BACKGROUND_COLOR", ((dwvb) dwwdVarH).b);
                            jSONObject4.put("TEXT_COLOR", ((dwvb) dwwdVarH).c);
                            ejwiVarJ7 = ejwi.j(jSONObject4);
                        } catch (JSONException e) {
                            dvhv.d("STATUS_BADGE", "Failed to convert StatusBadge to JSONObject", e);
                            ejwiVarJ7 = ejud.a;
                        }
                        if (!ejwiVarJ7.g()) {
                            break;
                        } else {
                            jSONObject3.put("STATUS_BADGE", ejwiVarJ7.c());
                            break;
                        }
                    case 3:
                        dwri dwriVarF = e().f();
                        try {
                            JSONObject jSONObject5 = new JSONObject();
                            JSONArray jSONArray = new JSONArray();
                            ekqh it = ((dwoa) dwriVarF).a.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    dwrh dwrhVar = (dwrh) it.next();
                                    try {
                                        jSONObject2 = new JSONObject();
                                        jSONObject2.put("TEXT", dwrhVar.g());
                                        if (dwrhVar.e().g()) {
                                            jSONObject2.put("A11Y_TEXT", dwrhVar.e().c());
                                        }
                                    } catch (JSONException unused) {
                                        dvhv.c(dwri.d, "failed to convert RichCardButton to JSONObject");
                                        ejwiVarJ9 = ejud.a;
                                    }
                                    if (dwrhVar.f().g()) {
                                        ejwi ejwiVarI = ((dwqf) dwrhVar.f().c()).i();
                                        if (ejwiVarI.g()) {
                                            jSONObject2.put("LIGHTER_ICON", ejwiVarI.c());
                                            ejwiVarK = dwrhVar.d().k();
                                            if (ejwiVarK.g()) {
                                                ejwiVarJ9 = ejud.a;
                                            } else {
                                                jSONObject2.put("ACTION", ejwiVarK.c());
                                                jSONObject2.put("TEXT_COLOR", dwrhVar.c());
                                                jSONObject2.put("BACKGROUND_COLOR", dwrhVar.a());
                                                jSONObject2.put("BORDER_COLOR", dwrhVar.b());
                                                jSONObject2.put("ENABLED", dwrhVar.h());
                                                ejwiVarJ9 = ejwi.j(jSONObject2);
                                            }
                                            if (ejwiVarJ9.g()) {
                                            }
                                        } else {
                                            dvhv.c(dwri.d, "failed to convert LighterIcon to JSONObject");
                                            ejwiVarJ9 = ejud.a;
                                            if (ejwiVarJ9.g()) {
                                                jSONArray.put(ejwiVarJ9.c());
                                            } else {
                                                ejwiVarJ8 = ejud.a;
                                            }
                                        }
                                    } else {
                                        ejwiVarK = dwrhVar.d().k();
                                        if (ejwiVarK.g()) {
                                        }
                                        if (ejwiVarJ9.g()) {
                                        }
                                    }
                                } else {
                                    jSONObject5.put("BUTTONS", jSONArray);
                                    jSONObject5.put("ORIENTATION", ((dwoa) dwriVarF).b);
                                    ejwi ejwiVar = ((dwoa) dwriVarF).c;
                                    if (ejwiVar.g()) {
                                        jSONObject5.put("HORIZONTAL_ALIGNMENT", ejwiVar.c());
                                    }
                                    ejwiVarJ8 = ejwi.j(jSONObject5);
                                }
                            }
                        } catch (JSONException unused2) {
                            dvhv.c(dwri.d, "failed to convert RichCardButtons to JSONObject");
                            ejwiVarJ8 = ejud.a;
                        }
                        if (!ejwiVarJ8.g()) {
                            break;
                        } else {
                            jSONObject3.put("RICH_CARD_BUTTONS", ejwiVarJ8.c());
                            break;
                        }
                    case 4:
                        dwvn dwvnVarC = e().c();
                        JSONObject jSONObject6 = new JSONObject();
                        try {
                            jSONObject6.put("LINE_COLOR", ((dwur) dwvnVarC).a);
                            jSONObject6.put("LINE_WIDTH", ((dwur) dwvnVarC).b);
                            ejwiVarJ10 = ejwi.j(jSONObject6);
                        } catch (JSONException e2) {
                            dvhv.d("HORIZONTAL_LINE", "Failed to convert Horizontal line to JSONObject.", e2);
                            ejwiVarJ10 = ejud.a;
                        }
                        if (!ejwiVarJ10.g()) {
                            break;
                        } else {
                            jSONObject3.put("HORIZONTAL_LINE", ejwiVarJ10.c());
                            break;
                        }
                    case 5:
                        dwvl dwvlVarB = e().b();
                        JSONObject jSONObject7 = new JSONObject();
                        try {
                            JSONArray jSONArray2 = new JSONArray();
                            ekqh it2 = ((dwun) dwvlVarB).a.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    dwvk dwvkVar = (dwvk) it2.next();
                                    JSONObject jSONObject8 = new JSONObject();
                                    try {
                                        jSONObject8.put("DISPLAY_TEXT", dwvkVar.c());
                                        ejwi ejwiVarI2 = dwvkVar.b().i();
                                        if (ejwiVarI2.g()) {
                                            jSONObject8.put("LIGHTER_ICON", ejwiVarI2.c());
                                            ejwi ejwiVarK2 = dwvkVar.a().k();
                                            if (ejwiVarK2.g()) {
                                                jSONObject8.put("ACTION", ejwiVarK2.c());
                                                jSONObject8.put("ICON", dvhy.f(dwvkVar.d()));
                                                ejwiVarJ12 = ejwi.j(jSONObject8);
                                            } else {
                                                dvhv.c("HorizontalButton", "Failed to convert action to JSONObject in horizontal layout button.");
                                                ejwiVarJ12 = ejud.a;
                                            }
                                        } else {
                                            dvhv.c("HorizontalButton", "Failed to convert Lighter Icon to JSONObject in horizontal layout button.");
                                            ejwiVarJ12 = ejud.a;
                                        }
                                    } catch (JSONException e3) {
                                        dvhv.d("HorizontalButton", "Failed to convert vertical layout button to JSONObject in horizontal layout button.", e3);
                                        ejwiVarJ12 = ejud.a;
                                    }
                                    if (ejwiVarJ12.g()) {
                                        jSONArray2.put(ejwiVarJ12.c());
                                    } else {
                                        dvhv.c("HorizontalButton", "Failed to get vertical layout button from JSONObject in horizontal layout Button");
                                        ejwiVarJ11 = ejud.a;
                                    }
                                } else {
                                    jSONObject7.put("VERTICAL_LAYOUT_BUTTONS", jSONArray2);
                                    ejwiVarJ11 = ejwi.j(jSONObject7);
                                }
                            }
                        } catch (JSONException unused3) {
                            dvhv.c("HorizontalButton", "Failed to convert Horizontal layout button to JSONObject.");
                            ejwiVarJ11 = ejud.a;
                        }
                        if (!ejwiVarJ11.g()) {
                            break;
                        } else {
                            jSONObject3.put("HORIZONTAL_LAYOUT_BUTTONS", ejwiVarJ11.c());
                            break;
                        }
                    case 6:
                        ejwi ejwiVarI3 = e().d().i();
                        if (!ejwiVarI3.g()) {
                            break;
                        } else {
                            jSONObject3.put("IMAGE_ELEMENT", ejwiVarI3.c());
                            break;
                        }
                    case 7:
                        break;
                    case 8:
                        if (!fbfm.n()) {
                            dvhv.c(a, "Cannot convert media element to JSONObject, please enable direct-download flag.");
                            break;
                        } else {
                            ejwi ejwiVarI4 = e().e().i();
                            if (!ejwiVarI4.g()) {
                                break;
                            } else {
                                jSONObject3.put("MEDIA_ELEMENT", ejwiVarI4.c());
                                break;
                            }
                        }
                    default:
                        dvhv.c(a, "Failed to convert UiElement to JSONObject, unimplemented type: " + String.valueOf(h()));
                        break;
                }
                return ejud.a;
            }
            dwsa dwsaVarG = e().g();
            JSONObject jSONObject9 = new JSONObject();
            JSONArray jSONArray3 = new JSONArray();
            ekgb ekgbVar2 = ((dwiw) dwsaVarG).a;
            int i2 = ((ekoe) ekgbVar2).c;
            int i3 = 0;
            while (true) {
                if (i3 < i2) {
                    dwrl dwrlVar = (dwrl) ekgbVar2.get(i3);
                    JSONObject jSONObject10 = new JSONObject();
                    try {
                        jSONObject10.put("RAW_TEXT", dwrlVar.e());
                        if (dwrlVar.d().g()) {
                            jSONObject10.put("SKIP_LEADING_NEWLINE", dwrlVar.d().c());
                        }
                        if (dwrlVar.c().g()) {
                            jSONObject10.put("PREDEFINED_STYLE", ((dwru) dwrlVar.c().c()).g);
                        }
                    } catch (JSONException e4) {
                        e = e4;
                        str = str2;
                        ekgbVar = ekgbVar2;
                        i = i2;
                    }
                    if (dwrlVar.b().g()) {
                        JSONArray jSONArray4 = new JSONArray();
                        ekqh it3 = ((ekgb) dwrlVar.b().c()).iterator();
                        while (it3.hasNext()) {
                            dwrq dwrqVar = (dwrq) it3.next();
                            JSONObject jSONObject11 = new JSONObject();
                            try {
                                jSONObject11.put(str2, dwrqVar.a().d);
                                if (dwrqVar.a().ordinal() == 1) {
                                    jSONObject11.put("INDENTATION", dwrqVar.b());
                                }
                                ejwiVarJ6 = ejwi.j(jSONObject11);
                            } catch (JSONException e5) {
                                dvhv.d("RICH_TEXT", "Failed to convert LineStyle to JSONObject", e5);
                                ejwiVarJ6 = ejud.a;
                            }
                            if (ejwiVarJ6.g()) {
                                jSONArray4.put(ejwiVarJ6.c());
                            } else {
                                ejwiVarJ2 = ejud.a;
                                str = str2;
                                ekgbVar = ekgbVar2;
                                i = i2;
                                if (ejwiVarJ2.g()) {
                                    jSONArray3.put(ejwiVarJ2.c());
                                    i3++;
                                    str2 = str;
                                    ekgbVar2 = ekgbVar;
                                    i2 = i;
                                } else {
                                    ejwiVarJ = ejud.a;
                                }
                            }
                        }
                        jSONObject10.put("LINE_STYLE", jSONArray4);
                        if (dwrlVar.a().g()) {
                            str = str2;
                            ekgbVar = ekgbVar2;
                            i = i2;
                        } else {
                            JSONArray jSONArray5 = new JSONArray();
                            ekqh it4 = ((ekgb) dwrlVar.a().c()).iterator();
                            while (it4.hasNext()) {
                                dwrn dwrnVar = (dwrn) it4.next();
                                JSONObject jSONObject12 = new JSONObject();
                                try {
                                    jSONObject12.put("START_INDEX", dwrnVar.b());
                                    jSONObject12.put("END_INDEX", dwrnVar.a());
                                    JSONArray jSONArray6 = new JSONArray();
                                    ekqh it5 = dwrnVar.c().iterator();
                                    while (true) {
                                        if (it5.hasNext()) {
                                            dwrv dwrvVar = (dwrv) it5.next();
                                            JSONObject jSONObject13 = new JSONObject();
                                            try {
                                                jSONObject13.put(str2, dwrvVar.b().n);
                                                str = str2;
                                            } catch (JSONException unused4) {
                                                str = str2;
                                            }
                                            switch (dwrvVar.b().ordinal()) {
                                                case 7:
                                                    ekgbVar = ekgbVar2;
                                                    i = i2;
                                                    jSONObject13.put("STYLE", dwrvVar.d());
                                                    try {
                                                        ejwiVarJ4 = ejwi.j(jSONObject13);
                                                        if (ejwiVarJ4.g()) {
                                                            jSONArray6.put(ejwiVarJ4.c());
                                                            str2 = str;
                                                            ekgbVar2 = ekgbVar;
                                                            i2 = i;
                                                        } else {
                                                            ejwiVarJ3 = ejud.a;
                                                        }
                                                    } catch (JSONException e6) {
                                                        e = e6;
                                                        dvhv.c("FormattedTextSpan", "Failed to convert FormattedTextSpan to JSONObject. ".concat(e.toString()));
                                                        ejwiVarJ3 = ejud.a;
                                                        if (ejwiVarJ3.g()) {
                                                        }
                                                    }
                                                    break;
                                                case 8:
                                                    ekgbVar = ekgbVar2;
                                                    i = i2;
                                                    jSONObject13.put("STYLE", dwrvVar.a());
                                                    ejwiVarJ4 = ejwi.j(jSONObject13);
                                                    if (ejwiVarJ4.g()) {
                                                    }
                                                    break;
                                                case 9:
                                                    ekgbVar = ekgbVar2;
                                                    i = i2;
                                                    jSONObject13.put("STYLE", dwrvVar.h());
                                                    ejwiVarJ4 = ejwi.j(jSONObject13);
                                                    if (ejwiVarJ4.g()) {
                                                    }
                                                    break;
                                                case 10:
                                                    ekgbVar = ekgbVar2;
                                                    i = i2;
                                                    JSONArray jSONArray7 = new JSONArray();
                                                    ekqh it6 = dwrvVar.l().iterator();
                                                    while (it6.hasNext()) {
                                                        jSONArray7.put(((dwrz) it6.next()).j);
                                                    }
                                                    jSONObject13.put("STYLE", jSONArray7);
                                                    ejwiVarJ4 = ejwi.j(jSONObject13);
                                                    if (ejwiVarJ4.g()) {
                                                    }
                                                    break;
                                                case 11:
                                                    ekgbVar = ekgbVar2;
                                                    i = i2;
                                                    jSONObject13.put("STYLE", dwrvVar.e());
                                                    ejwiVarJ4 = ejwi.j(jSONObject13);
                                                    if (ejwiVarJ4.g()) {
                                                    }
                                                    break;
                                                case 12:
                                                    try {
                                                        dwrp dwrpVarF = dwrvVar.f();
                                                        jSONObject = new JSONObject();
                                                        ekgbVar = ekgbVar2;
                                                        i = i2;
                                                        try {
                                                            jSONObject.put(VCardConstants.PROPERTY_URL, ((dwoj) dwrpVarF).a);
                                                        } catch (JSONException e7) {
                                                            dvhv.c("RICH_TEXT", "Failed to convert LighterHyperLink to JSONObject. ".concat(e7.toString()));
                                                            ejwiVarJ5 = ejud.a;
                                                        }
                                                    } catch (JSONException unused5) {
                                                        ekgbVar = ekgbVar2;
                                                        i = i2;
                                                        dvhv.c("RICH_TEXT", "Failed to convert text style to JSONObject");
                                                        ejwiVarJ4 = ejud.a;
                                                        if (ejwiVarJ4.g()) {
                                                        }
                                                    }
                                                    try {
                                                        ejwiVarJ5 = ejwi.j(jSONObject);
                                                        if (ejwiVarJ5.g()) {
                                                            jSONObject13.put("STYLE", ejwiVarJ5.c());
                                                        }
                                                        ejwiVarJ4 = ejwi.j(jSONObject13);
                                                    } catch (JSONException unused6) {
                                                        dvhv.c("RICH_TEXT", "Failed to convert text style to JSONObject");
                                                        ejwiVarJ4 = ejud.a;
                                                        if (ejwiVarJ4.g()) {
                                                        }
                                                    }
                                                    if (ejwiVarJ4.g()) {
                                                    }
                                                    break;
                                                default:
                                                    ekgbVar = ekgbVar2;
                                                    i = i2;
                                                    ejwiVarJ4 = ejwi.j(jSONObject13);
                                                    if (ejwiVarJ4.g()) {
                                                    }
                                                    break;
                                            }
                                        } else {
                                            str = str2;
                                            ekgbVar = ekgbVar2;
                                            i = i2;
                                            jSONObject12.put("TEXT_STYLE_LIST", jSONArray6);
                                            ejwiVarJ3 = ejwi.j(jSONObject12);
                                        }
                                    }
                                } catch (JSONException e8) {
                                    e = e8;
                                    str = str2;
                                    ekgbVar = ekgbVar2;
                                    i = i2;
                                }
                                if (ejwiVarJ3.g()) {
                                    try {
                                        ejwiVarJ2 = ejud.a;
                                    } catch (JSONException e9) {
                                        e = e9;
                                        dvhv.d("RICH_TEXT", "Failed to convert FormattedLine to JSONObject.", e);
                                        ejwiVarJ2 = ejud.a;
                                        if (ejwiVarJ2.g()) {
                                        }
                                    }
                                    if (ejwiVarJ2.g()) {
                                    }
                                } else {
                                    jSONArray5.put(ejwiVarJ3.c());
                                    str2 = str;
                                    ekgbVar2 = ekgbVar;
                                    i2 = i;
                                }
                            }
                            str = str2;
                            ekgbVar = ekgbVar2;
                            i = i2;
                            jSONObject10.put("FORMATTED_TEXT_SPANS", jSONArray5);
                        }
                        ejwiVarJ2 = ejwi.j(jSONObject10);
                        if (ejwiVarJ2.g()) {
                        }
                    } else {
                        if (dwrlVar.a().g()) {
                        }
                        ejwiVarJ2 = ejwi.j(jSONObject10);
                        if (ejwiVarJ2.g()) {
                        }
                    }
                } else {
                    try {
                        jSONObject9.put("FORMATTED_LINES", jSONArray3);
                        ejwiVarJ = ejwi.j(jSONObject9);
                    } catch (JSONException unused7) {
                        dvhv.c("RICH_TEXT", "Failed to convert RichText to JSONObject. ");
                        ejwiVarJ = ejud.a;
                    }
                }
            }
            if (!ejwiVarJ.g()) {
                return ejud.a;
            }
            jSONObject3.put("RICH_TEXT", ejwiVarJ.c());
            jSONObject3.put("PADDING_START", c());
            jSONObject3.put("PADDING_TOP", d());
            jSONObject3.put("PADDING_BOTTOM", a());
            jSONObject3.put("PADDING_END", b());
            jSONObject3.put("USE_INCOMING_OUTGOING_COLORS", f());
            return ejwi.j(jSONObject3);
        } catch (JSONException e10) {
            dvhv.d(a, "Failed to convert UiElement to JSONObject.", e10);
            return ejud.a;
        }
    }
}
