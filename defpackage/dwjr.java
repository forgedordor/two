package defpackage;

import com.android.vcard.VCardConstants;
import java.util.Collection;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: PG */
/* loaded from: classes4.dex */
public abstract class dwjr {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static dwjk f() {
        dwmf dwmfVar = new dwmf();
        dwmfVar.c(0L);
        dwmfVar.s();
        return dwmfVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:134:0x01d4 */
    /* JADX DEBUG: Multi-variable search result rejected for r11v2, resolved type: java.lang.String */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0257 A[Catch: JSONException -> 0x0319, TryCatch #6 {JSONException -> 0x0319, blocks: (B:7:0x002e, B:9:0x0041, B:10:0x0048, B:12:0x004e, B:13:0x0055, B:15:0x005b, B:16:0x0062, B:18:0x0068, B:33:0x00ca, B:35:0x00d0, B:32:0x00c3, B:36:0x00d9, B:40:0x00ec, B:44:0x0122, B:46:0x0128, B:48:0x0130, B:43:0x0119, B:49:0x013b, B:52:0x0147, B:78:0x01e1, B:80:0x01e7, B:82:0x01ea, B:76:0x01d4, B:77:0x01da, B:83:0x01f5, B:99:0x0251, B:101:0x0257, B:103:0x025a, B:96:0x0240, B:98:0x024a, B:104:0x0265, B:105:0x026e, B:106:0x0277, B:107:0x027b, B:109:0x0289, B:111:0x028c, B:112:0x02a2, B:113:0x02aa, B:114:0x02b2, B:116:0x02c0, B:117:0x02ca, B:119:0x02d8, B:120:0x02e2, B:122:0x02ea, B:126:0x02ff, B:128:0x0307, B:129:0x0310, B:19:0x006c, B:23:0x007d, B:25:0x008b, B:29:0x00b9, B:26:0x009b, B:28:0x00a9, B:30:0x00bc, B:84:0x01fe, B:86:0x0204, B:88:0x0212, B:89:0x0215, B:90:0x021e, B:92:0x0226, B:94:0x0234, B:95:0x0237, B:41:0x00f2), top: B:146:0x002e, inners: #2, #4, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:103:0x025a A[Catch: JSONException -> 0x0319, TryCatch #6 {JSONException -> 0x0319, blocks: (B:7:0x002e, B:9:0x0041, B:10:0x0048, B:12:0x004e, B:13:0x0055, B:15:0x005b, B:16:0x0062, B:18:0x0068, B:33:0x00ca, B:35:0x00d0, B:32:0x00c3, B:36:0x00d9, B:40:0x00ec, B:44:0x0122, B:46:0x0128, B:48:0x0130, B:43:0x0119, B:49:0x013b, B:52:0x0147, B:78:0x01e1, B:80:0x01e7, B:82:0x01ea, B:76:0x01d4, B:77:0x01da, B:83:0x01f5, B:99:0x0251, B:101:0x0257, B:103:0x025a, B:96:0x0240, B:98:0x024a, B:104:0x0265, B:105:0x026e, B:106:0x0277, B:107:0x027b, B:109:0x0289, B:111:0x028c, B:112:0x02a2, B:113:0x02aa, B:114:0x02b2, B:116:0x02c0, B:117:0x02ca, B:119:0x02d8, B:120:0x02e2, B:122:0x02ea, B:126:0x02ff, B:128:0x0307, B:129:0x0310, B:19:0x006c, B:23:0x007d, B:25:0x008b, B:29:0x00b9, B:26:0x009b, B:28:0x00a9, B:30:0x00bc, B:84:0x01fe, B:86:0x0204, B:88:0x0212, B:89:0x0215, B:90:0x021e, B:92:0x0226, B:94:0x0234, B:95:0x0237, B:41:0x00f2), top: B:146:0x002e, inners: #2, #4, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:124:0x02fb  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00b9 A[Catch: JSONException -> 0x00c3, TryCatch #2 {JSONException -> 0x00c3, blocks: (B:19:0x006c, B:23:0x007d, B:25:0x008b, B:29:0x00b9, B:26:0x009b, B:28:0x00a9, B:30:0x00bc), top: B:140:0x006c, outer: #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01e7 A[Catch: JSONException -> 0x0319, TryCatch #6 {JSONException -> 0x0319, blocks: (B:7:0x002e, B:9:0x0041, B:10:0x0048, B:12:0x004e, B:13:0x0055, B:15:0x005b, B:16:0x0062, B:18:0x0068, B:33:0x00ca, B:35:0x00d0, B:32:0x00c3, B:36:0x00d9, B:40:0x00ec, B:44:0x0122, B:46:0x0128, B:48:0x0130, B:43:0x0119, B:49:0x013b, B:52:0x0147, B:78:0x01e1, B:80:0x01e7, B:82:0x01ea, B:76:0x01d4, B:77:0x01da, B:83:0x01f5, B:99:0x0251, B:101:0x0257, B:103:0x025a, B:96:0x0240, B:98:0x024a, B:104:0x0265, B:105:0x026e, B:106:0x0277, B:107:0x027b, B:109:0x0289, B:111:0x028c, B:112:0x02a2, B:113:0x02aa, B:114:0x02b2, B:116:0x02c0, B:117:0x02ca, B:119:0x02d8, B:120:0x02e2, B:122:0x02ea, B:126:0x02ff, B:128:0x0307, B:129:0x0310, B:19:0x006c, B:23:0x007d, B:25:0x008b, B:29:0x00b9, B:26:0x009b, B:28:0x00a9, B:30:0x00bc, B:84:0x01fe, B:86:0x0204, B:88:0x0212, B:89:0x0215, B:90:0x021e, B:92:0x0226, B:94:0x0234, B:95:0x0237, B:41:0x00f2), top: B:146:0x002e, inners: #2, #4, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01ea A[Catch: JSONException -> 0x0319, TryCatch #6 {JSONException -> 0x0319, blocks: (B:7:0x002e, B:9:0x0041, B:10:0x0048, B:12:0x004e, B:13:0x0055, B:15:0x005b, B:16:0x0062, B:18:0x0068, B:33:0x00ca, B:35:0x00d0, B:32:0x00c3, B:36:0x00d9, B:40:0x00ec, B:44:0x0122, B:46:0x0128, B:48:0x0130, B:43:0x0119, B:49:0x013b, B:52:0x0147, B:78:0x01e1, B:80:0x01e7, B:82:0x01ea, B:76:0x01d4, B:77:0x01da, B:83:0x01f5, B:99:0x0251, B:101:0x0257, B:103:0x025a, B:96:0x0240, B:98:0x024a, B:104:0x0265, B:105:0x026e, B:106:0x0277, B:107:0x027b, B:109:0x0289, B:111:0x028c, B:112:0x02a2, B:113:0x02aa, B:114:0x02b2, B:116:0x02c0, B:117:0x02ca, B:119:0x02d8, B:120:0x02e2, B:122:0x02ea, B:126:0x02ff, B:128:0x0307, B:129:0x0310, B:19:0x006c, B:23:0x007d, B:25:0x008b, B:29:0x00b9, B:26:0x009b, B:28:0x00a9, B:30:0x00bc, B:84:0x01fe, B:86:0x0204, B:88:0x0212, B:89:0x0215, B:90:0x021e, B:92:0x0226, B:94:0x0234, B:95:0x0237, B:41:0x00f2), top: B:146:0x002e, inners: #2, #4, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0226 A[Catch: JSONException -> 0x0249, TryCatch #4 {JSONException -> 0x0249, blocks: (B:84:0x01fe, B:86:0x0204, B:88:0x0212, B:89:0x0215, B:90:0x021e, B:92:0x0226, B:94:0x0234, B:95:0x0237), top: B:143:0x01fe, outer: #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0240 A[Catch: JSONException -> 0x0319, TRY_ENTER, TryCatch #6 {JSONException -> 0x0319, blocks: (B:7:0x002e, B:9:0x0041, B:10:0x0048, B:12:0x004e, B:13:0x0055, B:15:0x005b, B:16:0x0062, B:18:0x0068, B:33:0x00ca, B:35:0x00d0, B:32:0x00c3, B:36:0x00d9, B:40:0x00ec, B:44:0x0122, B:46:0x0128, B:48:0x0130, B:43:0x0119, B:49:0x013b, B:52:0x0147, B:78:0x01e1, B:80:0x01e7, B:82:0x01ea, B:76:0x01d4, B:77:0x01da, B:83:0x01f5, B:99:0x0251, B:101:0x0257, B:103:0x025a, B:96:0x0240, B:98:0x024a, B:104:0x0265, B:105:0x026e, B:106:0x0277, B:107:0x027b, B:109:0x0289, B:111:0x028c, B:112:0x02a2, B:113:0x02aa, B:114:0x02b2, B:116:0x02c0, B:117:0x02ca, B:119:0x02d8, B:120:0x02e2, B:122:0x02ea, B:126:0x02ff, B:128:0x0307, B:129:0x0310, B:19:0x006c, B:23:0x007d, B:25:0x008b, B:29:0x00b9, B:26:0x009b, B:28:0x00a9, B:30:0x00bc, B:84:0x01fe, B:86:0x0204, B:88:0x0212, B:89:0x0215, B:90:0x021e, B:92:0x0226, B:94:0x0234, B:95:0x0237, B:41:0x00f2), top: B:146:0x002e, inners: #2, #4, #5 }] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v5, types: [boolean] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ejwi i(JSONObject jSONObject) throws JSONException {
        int iOrdinal;
        ejwi ejwiVarJ;
        ejwi ejwiVarJ2;
        String strG;
        ejwi ejwiVarJ3;
        ejwi ejwiVarJ4;
        ejwi ejwiVarJ5;
        if (!jSONObject.has("ACTION_TYPE")) {
            dvhv.c("Action", "failed to convert JSONObject to Action, missing necessary properties");
            return ejud.a;
        }
        dwjk dwjkVarF = f();
        try {
            String str = "failed to convert JSONObject to UrlAction";
            dwjkVarF.c(jSONObject.getLong("ACTION_TRIGGERED_LOG_ID"));
            if (jSONObject.has("TRACE_ID")) {
                dwjkVarF.o(jSONObject.getString("TRACE_ID"));
            }
            if (jSONObject.has("MESSAGE_ID")) {
                dwjkVarF.k(jSONObject.getString("MESSAGE_ID"));
            }
            if (jSONObject.has("EVENT_CALLBACK_PAYLOAD")) {
                dwjkVarF.j(jSONObject.getString("EVENT_CALLBACK_PAYLOAD"));
            }
            if (jSONObject.has("EVENT_CALLBACK_DESTINATION")) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("EVENT_CALLBACK_DESTINATION");
                try {
                    int iB = dwjm.b(jSONObject2.getInt("EVENT_CALLBACK_DESTINATION_TYPE")) - 1;
                    if (iB == 0) {
                        ejwiVarJ5 = ejwi.j(dwkj.a);
                    } else if (iB != 1) {
                        ejwi ejwiVarC = dwpr.c(jSONObject2.getJSONObject("EVENT_CALLBACK_DESTINATION"));
                        ejwiVarJ5 = ejwiVarC.g() ? ejwi.j(new dwki((dwpr) ejwiVarC.c())) : ejud.a;
                    } else {
                        ejwi ejwiVarF = dwpk.f(jSONObject2.getJSONObject("EVENT_CALLBACK_DESTINATION"));
                        if (ejwiVarF.g()) {
                            ejwiVarJ5 = ejwi.j(new dwkh((dwpk) ejwiVarF.c()));
                        }
                    }
                } catch (JSONException unused) {
                    dvhv.c("Action", "failed to convert JSONObject to EventCallbackDestination");
                    ejwiVarJ5 = ejud.a;
                }
                if (ejwiVarJ5.g()) {
                    dwjkVarF.g((dwjl) ejwiVarJ5.c());
                }
            }
            switch (dwjj.b(jSONObject.getString("ACTION_TYPE")).ordinal()) {
                case 0:
                    dvhv.c("Action", "failed to convert JSONObject to Action encounter UNKNOWN Action type");
                    break;
                case 1:
                    ejwi ejwiVarA = dwjq.a(jSONObject.getJSONObject("ACTION_PAYLOAD"));
                    if (ejwiVarA.g()) {
                        dwjkVarF.m((dwjq) ejwiVarA.c());
                    }
                    iOrdinal = dwjj.b(jSONObject.getString("EVENT_CALLBACK_FAILURE_ACTION_TYPE")).ordinal();
                    if (iOrdinal != 6) {
                        if (iOrdinal != 8) {
                            dvhv.c("Action", "failed to convert JSONObject to Action, unsupported event callback failure action type");
                            break;
                        } else {
                            dwjkVarF.i(jSONObject.getString("EVENT_CALLBACK_FAILURE_ACTION_PAYLOAD"));
                        }
                    }
                    break;
                case 2:
                    ejwi ejwiVarA2 = dwjq.a(jSONObject.getJSONObject("ACTION_PAYLOAD"));
                    if (ejwiVarA2.g()) {
                        dwjkVarF.l((dwjq) ejwiVarA2.c());
                    }
                    iOrdinal = dwjj.b(jSONObject.getString("EVENT_CALLBACK_FAILURE_ACTION_TYPE")).ordinal();
                    if (iOrdinal != 6) {
                    }
                    break;
                case 3:
                    dwjkVarF.e(jSONObject.getString("ACTION_PAYLOAD"));
                    iOrdinal = dwjj.b(jSONObject.getString("EVENT_CALLBACK_FAILURE_ACTION_TYPE")).ordinal();
                    if (iOrdinal != 6) {
                    }
                    break;
                case 4:
                    dwjkVarF.q(jSONObject.getString("ACTION_PAYLOAD"));
                    iOrdinal = dwjj.b(jSONObject.getString("EVENT_CALLBACK_FAILURE_ACTION_TYPE")).ordinal();
                    if (iOrdinal != 6) {
                    }
                    break;
                case 5:
                    ejwi ejwiVarL = dwqs.l(jSONObject.getJSONObject("ACTION_PAYLOAD"));
                    if (!ejwiVarL.g()) {
                        break;
                    } else {
                        dwmh dwmhVar = new dwmh();
                        dwmhVar.b((dwqs) ejwiVarL.c());
                        dwjkVarF.r(dwmhVar.a());
                        iOrdinal = dwjj.b(jSONObject.getString("EVENT_CALLBACK_FAILURE_ACTION_TYPE")).ordinal();
                        if (iOrdinal != 6) {
                        }
                        break;
                    }
                    break;
                case 6:
                    dwjkVarF.t();
                    iOrdinal = dwjj.b(jSONObject.getString("EVENT_CALLBACK_FAILURE_ACTION_TYPE")).ordinal();
                    if (iOrdinal != 6) {
                    }
                    break;
                case 7:
                    dwjkVarF.d(jSONObject.getString("ACTION_PAYLOAD"));
                    iOrdinal = dwjj.b(jSONObject.getString("EVENT_CALLBACK_FAILURE_ACTION_TYPE")).ordinal();
                    if (iOrdinal != 6) {
                    }
                    break;
                case 8:
                    dwjkVarF.n(jSONObject.getString("ACTION_PAYLOAD"));
                    iOrdinal = dwjj.b(jSONObject.getString("EVENT_CALLBACK_FAILURE_ACTION_TYPE")).ordinal();
                    if (iOrdinal != 6) {
                    }
                    break;
                case 9:
                    JSONObject jSONObject3 = jSONObject.getJSONObject("ACTION_PAYLOAD");
                    dwmh dwmhVar2 = new dwmh();
                    try {
                    } catch (JSONException e) {
                        dvhv.d("Action", "failed to convert JSONObject to OverlayActionPayload.", e);
                        ejwiVarJ = ejud.a;
                    }
                    if (jSONObject3.has("REACTION_OVERLAY_HEADER")) {
                        ejwi ejwiVarL2 = dwqs.l(jSONObject3.getJSONObject("REACTION_OVERLAY_HEADER"));
                        if (ejwiVarL2.g()) {
                            dwmhVar2.b((dwqs) ejwiVarL2.c());
                            if (jSONObject3.has("STACKED_REACTION_WEB_VIEW")) {
                                ejwiVarJ = ejwi.j(dwmhVar2.a());
                                if (ejwiVarJ.g()) {
                                }
                            } else {
                                ejwi ejwiVarC2 = dwqa.c(jSONObject3.getJSONObject("STACKED_REACTION_WEB_VIEW"));
                                if (ejwiVarC2.g()) {
                                    dwmhVar2.c((dwqa) ejwiVarC2.c());
                                    ejwiVarJ = ejwi.j(dwmhVar2.a());
                                    if (ejwiVarJ.g()) {
                                    }
                                } else {
                                    ejwiVarJ = ejud.a;
                                    if (ejwiVarJ.g()) {
                                    }
                                }
                            }
                        } else {
                            ejwiVarJ = ejud.a;
                            if (ejwiVarJ.g()) {
                                break;
                            } else {
                                dwjkVarF.r((dwjo) ejwiVarJ.c());
                            }
                        }
                    } else if (jSONObject3.has("STACKED_REACTION_WEB_VIEW")) {
                    }
                    iOrdinal = dwjj.b(jSONObject.getString("EVENT_CALLBACK_FAILURE_ACTION_TYPE")).ordinal();
                    if (iOrdinal != 6) {
                    }
                    break;
                case 10:
                    JSONObject jSONObject4 = jSONObject.getJSONObject("ACTION_PAYLOAD");
                    if (jSONObject4.has(VCardConstants.PROPERTY_URL) && jSONObject4.has("REPLACEMENTS")) {
                        try {
                            JSONArray jSONArray = jSONObject4.getJSONArray("REPLACEMENTS");
                            dwoo dwooVar = new dwoo();
                            int i = ekgb.d;
                            ekfw ekfwVar = new ekfw();
                            int i2 = 0;
                            while (true) {
                                if (i2 < jSONArray.length()) {
                                    JSONObject jSONObject5 = jSONArray.getJSONObject(i2);
                                    if (jSONObject5.has("PATTERN") && jSONObject5.has("SUBSTITUTE")) {
                                        dwoq dwoqVar = new dwoq();
                                        try {
                                            dwoqVar.b(jSONObject5.getString("PATTERN"));
                                            dwoqVar.c(jSONObject5.getInt("SUBSTITUTE"));
                                            ejwiVarJ3 = ejwi.j(dwoqVar.a());
                                        } catch (JSONException unused2) {
                                            ejwiVarJ3 = ejud.a;
                                        }
                                    } else {
                                        dvhv.c("UrlAction", "failed to convert JSONObject to UrlContentReplacement, missing necessary properties");
                                        ejwiVarJ3 = ejud.a;
                                    }
                                    strG = ejwiVarJ3.g();
                                    if (strG == 0) {
                                        dvhv.c("UrlAction", str);
                                        ejwiVarJ2 = ejud.a;
                                    } else {
                                        try {
                                            ekfwVar.h(ejwiVarJ3.c());
                                            i2++;
                                            str = str;
                                        } catch (JSONException unused3) {
                                            dvhv.c("UrlAction", strG);
                                            ejwiVarJ2 = ejud.a;
                                            if (!ejwiVarJ2.g()) {
                                            }
                                        }
                                    }
                                } else {
                                    dwooVar.b(ekfwVar.g());
                                    dwooVar.c(jSONObject4.getString(VCardConstants.PROPERTY_URL));
                                    ejwiVarJ2 = ejwi.j(dwooVar.a());
                                }
                            }
                        } catch (JSONException unused4) {
                            strG = str;
                        }
                    } else {
                        dvhv.c("UrlAction", "failed to convert JSONObject to UrlAction, missing necessary properties");
                        ejwiVarJ2 = ejud.a;
                    }
                    if (!ejwiVarJ2.g()) {
                        dwjkVarF.p((dwsk) ejwiVarJ2.c());
                        iOrdinal = dwjj.b(jSONObject.getString("EVENT_CALLBACK_FAILURE_ACTION_TYPE")).ordinal();
                        if (iOrdinal != 6) {
                        }
                        break;
                    } else {
                        break;
                    }
                case 11:
                    JSONObject jSONObject6 = jSONObject.getJSONObject("ACTION_PAYLOAD");
                    String str2 = dwqc.a;
                    try {
                        ekgb ekgbVarA = dvib.a(jSONObject6.getJSONArray("DECORATION_IDS_TO_ADD"));
                        ekgb ekgbVarA2 = dvib.a(jSONObject6.getJSONArray("DECORATION_IDS_TO_REMOVE"));
                        dwqb dwqbVarC = dwqc.c();
                        dwqbVarC.b(ekgbVarA);
                        dwqbVarC.c(ekgbVarA2);
                        ejwiVarJ4 = ejwi.j(dwqbVarC.a());
                    } catch (JSONException unused5) {
                        dvhv.c(dwqc.a, "Failed to convert the decoration id lists from JSON.");
                        ejwiVarJ4 = ejud.a;
                    }
                    if (!ejwiVarJ4.g()) {
                        dvhv.c("Action", "failed to convert JSON object to decoration transition action.");
                        break;
                    } else {
                        dwjkVarF.f((dwqc) ejwiVarJ4.c());
                        iOrdinal = dwjj.b(jSONObject.getString("EVENT_CALLBACK_FAILURE_ACTION_TYPE")).ordinal();
                        if (iOrdinal != 6) {
                        }
                        break;
                    }
                    break;
                default:
                    iOrdinal = dwjj.b(jSONObject.getString("EVENT_CALLBACK_FAILURE_ACTION_TYPE")).ordinal();
                    if (iOrdinal != 6) {
                    }
                    break;
            }
        } catch (JSONException e2) {
            dvhv.d("Action", "failed to convert JSONObject to Action", e2);
            return ejud.a;
        }
        return ejud.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r6v1, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    private static final boolean m(JSONObject jSONObject, String str, dwji dwjiVar) throws JSONException {
        ejwi ejwiVarJ;
        ejwi ejwiVarJ2;
        ejwi ejwiVarJ3;
        switch (dwjiVar.a().ordinal()) {
            case 0:
                dvhv.c("Action", "failed to convert Action to JSONObject due to Unknown action type");
                break;
            case 1:
                ejwi ejwiVarB = dwjiVar.d().b();
                if (ejwiVarB.g()) {
                    jSONObject.put(str, ejwiVarB.c());
                    break;
                }
                break;
            case 2:
                ejwi ejwiVarB2 = dwjiVar.c().b();
                if (ejwiVarB2.g()) {
                    jSONObject.put(str, ejwiVarB2.c());
                    break;
                }
                break;
            case 3:
                jSONObject.put(str, dwjiVar.i());
                break;
            case 4:
                jSONObject.put(str, dwjiVar.k());
                break;
            case 5:
                jSONObject.put("ACTION_TYPE", dwjj.COMPOSED_OVERLAY_ACTION);
                dwmh dwmhVar = new dwmh();
                dwmhVar.b(dwjiVar.f());
                ejwi ejwiVarC = dwjo.c(dwmhVar.a());
                if (ejwiVarC.g()) {
                    jSONObject.put(str, ejwiVarC.c());
                    break;
                }
                break;
            case 7:
                jSONObject.put(str, dwjiVar.h());
                break;
            case 8:
                jSONObject.put(str, dwjiVar.j());
                break;
            case 9:
                jSONObject.put("ACTION_TYPE", dwjj.COMPOSED_OVERLAY_ACTION);
                ejwi ejwiVarC2 = dwjo.c(dwjiVar.b());
                if (ejwiVarC2.g()) {
                    jSONObject.put(str, ejwiVarC2.c());
                    break;
                }
                break;
            case 10:
                dwsk dwskVarG = dwjiVar.g();
                JSONObject jSONObject2 = new JSONObject();
                try {
                    JSONArray jSONArray = new JSONArray();
                    ekqh it = dwskVarG.a().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            dwsj dwsjVar = (dwsj) it.next();
                            JSONObject jSONObject3 = new JSONObject();
                            try {
                                jSONObject3.put("PATTERN", dwsjVar.b());
                                jSONObject3.put("SUBSTITUTE", dwsjVar.a());
                                ejwiVarJ2 = ejwi.j(jSONObject3);
                            } catch (JSONException unused) {
                                dvhv.c("UrlAction", "failed to convert UrlContentReplacement to JSONObject");
                                ejwiVarJ2 = ejud.a;
                            }
                            if (ejwiVarJ2.g()) {
                                jSONArray.put(ejwiVarJ2.c());
                            } else {
                                ejwiVarJ = ejud.a;
                            }
                        } else {
                            jSONObject2.put("REPLACEMENTS", jSONArray);
                            jSONObject2.put(VCardConstants.PROPERTY_URL, dwskVarG.c());
                            ejwiVarJ = ejwi.j(jSONObject2);
                        }
                    }
                } catch (JSONException unused2) {
                    dvhv.c("UrlAction", "failed to convert ReplyActionPayload to JSONObject");
                    ejwiVarJ = ejud.a;
                }
                if (!ejwiVarJ.g()) {
                    dvhv.c("Action", "failed to convert UrlAction payload to json.");
                    break;
                } else {
                    jSONObject.put(str, ejwiVarJ.c());
                    break;
                }
            case 11:
                dwqc dwqcVarE = dwjiVar.e();
                JSONObject jSONObject4 = new JSONObject();
                try {
                    jSONObject4.put("DECORATION_IDS_TO_ADD", new JSONArray((Collection) dwqcVarE.a()));
                    jSONObject4.put("DECORATION_IDS_TO_REMOVE", new JSONArray((Collection) dwqcVarE.b()));
                    ejwiVarJ3 = ejwi.j(jSONObject4);
                } catch (JSONException unused3) {
                    dvhv.c(dwqc.a, "Failed to convert the decoration id lists to JSON.");
                    ejwiVarJ3 = ejud.a;
                }
                if (!ejwiVarJ3.g()) {
                    dvhv.c("Action", "Failed to convert decoration transition action to json.");
                    break;
                } else {
                    jSONObject.put(str, ejwiVarJ3.c());
                    break;
                }
        }
        return false;
    }

    public abstract long a();

    public abstract dwji b();

    public abstract dwji c();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final dwjj d() {
        return b().a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final dwjj e() {
        return c().a();
    }

    public abstract ejwi g();

    public abstract ejwi h();

    public abstract ejwi j();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00af A[Catch: JSONException -> 0x0119, TryCatch #1 {JSONException -> 0x0119, blocks: (B:3:0x0009, B:5:0x0013, B:6:0x0020, B:8:0x0033, B:25:0x00a9, B:27:0x00af, B:24:0x00a2, B:28:0x00b6, B:30:0x00c0, B:31:0x00cd, B:33:0x00d7, B:34:0x00e4, B:36:0x00f9, B:38:0x00fc, B:40:0x0111, B:42:0x0114, B:9:0x0040, B:21:0x0095, B:14:0x005e, B:16:0x006e, B:17:0x0076, B:18:0x007e, B:20:0x008e, B:22:0x009a), top: B:47:0x0009, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ejwi k() throws JSONException {
        ejwi ejwiVarJ;
        int iC;
        JSONObject jSONObject = new JSONObject();
        try {
            if (h().g()) {
                jSONObject.put("EVENT_CALLBACK_PAYLOAD", h().c());
            }
            jSONObject.put("ACTION_TRIGGERED_LOG_ID", a());
            if (g().g()) {
                Object objC = g().c();
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("EVENT_CALLBACK_DESTINATION_TYPE", ((dwjl) objC).c() - 1);
                    iC = ((dwjl) objC).c() - 1;
                } catch (JSONException unused) {
                    dvhv.c("Action", "failed to convert EventCallbackDestination to JSONObject");
                    ejwiVarJ = ejud.a;
                }
                if (iC != 1) {
                    if (iC == 2) {
                        ejwi ejwiVarD = ((dwjl) objC).b().d();
                        if (ejwiVarD.g()) {
                            jSONObject2.put("EVENT_CALLBACK_DESTINATION", ejwiVarD.c());
                        } else {
                            dvhv.c("Action", "failed to convert EventCallbackDestination to JSONObject, GroupId is not present");
                            ejwiVarJ = ejud.a;
                            if (ejwiVarJ.g()) {
                                jSONObject.put("EVENT_CALLBACK_DESTINATION", ejwiVarJ.c());
                            }
                        }
                    }
                    ejwiVarJ = ejwi.j(jSONObject2);
                    if (ejwiVarJ.g()) {
                    }
                } else {
                    ejwi ejwiVarG = ((dwjl) objC).a().g();
                    if (ejwiVarG.g()) {
                        jSONObject2.put("EVENT_CALLBACK_DESTINATION", ejwiVarG.c());
                        ejwiVarJ = ejwi.j(jSONObject2);
                        if (ejwiVarJ.g()) {
                        }
                    } else {
                        dvhv.c("Action", "failed to convert EventCallbackDestination to JSONObject, ContactId is not present");
                        ejwiVarJ = ejud.a;
                        if (ejwiVarJ.g()) {
                        }
                    }
                }
            }
            if (l().g()) {
                jSONObject.put("TRACE_ID", l().c());
            }
            if (j().g()) {
                jSONObject.put("MESSAGE_ID", j().c());
            }
            jSONObject.put("ACTION_TYPE", d());
            if (!m(jSONObject, "ACTION_PAYLOAD", b())) {
                return ejud.a;
            }
            jSONObject.put("EVENT_CALLBACK_FAILURE_ACTION_TYPE", e());
            return !m(jSONObject, "EVENT_CALLBACK_FAILURE_ACTION_PAYLOAD", c()) ? ejud.a : ejwi.j(jSONObject);
        } catch (JSONException unused2) {
            dvhv.c("Action", "failed to convert Action to JSONObject");
            return ejud.a;
        }
    }

    public abstract ejwi l();
}
