package defpackage;

import com.android.vcard.VCardConstants;
import java.security.InvalidParameterException;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: PG */
/* loaded from: classes4.dex */
public abstract class dwvr {
    private static final String a = "dwvr";

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static dwvq g() {
        return new dwuu().f(new byte[0]);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static ejwi h(JSONObject jSONObject) throws JSONException {
        ejwi ejwiVarJ;
        dwvt dwvtVar;
        try {
            dwvq dwvqVarG = g();
            JSONObject jSONObject2 = jSONObject.getJSONObject("MEDIA_SOURCE");
            String str = dwvu.a;
            try {
                final int i = jSONObject2.getInt(VCardConstants.PARAM_TYPE);
                dwvtVar = (dwvt) ekeh.e(dwvt.values()).a(new ejwm() { // from class: dwvs
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejwm
                    public final boolean a(Object obj) {
                        return ((dwvt) obj).c == i;
                    }
                }).f();
            } catch (JSONException e) {
                dvhv.d(dwvu.a, "Failed to convert JSONObject to MediaSource.", e);
                ejwiVarJ = ejud.a;
            }
            if (dwvtVar == null) {
                throw new InvalidParameterException("Invalid SourceType.");
            }
            int iOrdinal = dwvtVar.ordinal();
            if (iOrdinal == 0) {
                ejwi ejwiVarC = dwsu.c(jSONObject2.getJSONObject("MEDIA_ID"));
                if (ejwiVarC.g()) {
                    ejwiVarJ = ejwi.j(new dwtq((dwsu) ejwiVarC.c()));
                } else {
                    dvhv.c(dwvu.a, "Failed to convert JSONObject to MediaSource.");
                    ejwiVarJ = ejud.a;
                }
            } else if (iOrdinal != 1) {
                dvhv.c(dwvu.a, "Failed to convert JSONObject to MediaSource, unsupported type: " + dwvtVar.toString());
                ejwiVarJ = ejud.a;
            } else {
                String string = jSONObject2.getString(VCardConstants.PROPERTY_URL);
                if (string == null) {
                    dvhv.c(dwvu.a, "Failed to convert JSONObject to MediaSource.");
                    ejwiVarJ = ejud.a;
                } else {
                    ejwiVarJ = ejwi.j(dwtt.a(string));
                }
            }
            if (!ejwiVarJ.g()) {
                dvhv.c(a, "Failed to convert MediaElement from JSONObject.");
                return ejud.a;
            }
            ((dwuu) dwvqVarG).a = (dwvu) ejwiVarJ.c();
            if (jSONObject.has("LOCAL_URI")) {
                ((dwuu) dwvqVarG).b = jSONObject.getString("LOCAL_URI");
            }
            if (jSONObject.has("THUMBNAIL")) {
                dwvqVarG.f(dvhy.k(jSONObject.getString("THUMBNAIL")));
            }
            dwvqVarG.e(jSONObject.getInt("WIDTH"));
            dwvqVarG.c(jSONObject.getInt("HEIGHT"));
            dwvqVarG.d(jSONObject.getString("MEDIA_DESCRIPTION"));
            return ejwi.j(dwvqVarG.b());
        } catch (JSONException e2) {
            dvhv.d(a, "Failed to convert MediaElement from JSONObject.", e2);
            return ejud.a;
        }
    }

    public abstract int a();

    public abstract int b();

    public abstract dwvu c();

    public abstract evqs d();

    public abstract String e();

    public abstract String f();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:19:0x006a A[Catch: JSONException -> 0x00c7, TryCatch #0 {JSONException -> 0x00c7, blocks: (B:2:0x0000, B:17:0x0064, B:19:0x006a, B:21:0x0079, B:22:0x0082, B:24:0x008c, B:25:0x009d, B:27:0x00bd, B:16:0x005b, B:3:0x0009, B:13:0x0055, B:8:0x0027, B:9:0x0034, B:11:0x0042, B:12:0x004c), top: B:32:0x0000, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00bd A[Catch: JSONException -> 0x00c7, TRY_LEAVE, TryCatch #0 {JSONException -> 0x00c7, blocks: (B:2:0x0000, B:17:0x0064, B:19:0x006a, B:21:0x0079, B:22:0x0082, B:24:0x008c, B:25:0x009d, B:27:0x00bd, B:16:0x005b, B:3:0x0009, B:13:0x0055, B:8:0x0027, B:9:0x0034, B:11:0x0042, B:12:0x004c), top: B:32:0x0000, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ejwi i() throws JSONException {
        ejwi ejwiVarJ;
        JSONObject jSONObject;
        int iOrdinal;
        try {
            JSONObject jSONObject2 = new JSONObject();
            dwvu dwvuVarC = c();
            try {
                jSONObject = new JSONObject();
                jSONObject.put(VCardConstants.PARAM_TYPE, dwvuVarC.b().c);
                iOrdinal = dwvuVarC.b().ordinal();
            } catch (JSONException e) {
                dvhv.d(dwvu.a, "Failed to convert MediaSource to JSONObject.", e);
                ejwiVarJ = ejud.a;
            }
            if (iOrdinal == 0) {
                ejwi ejwiVarD = dwvuVarC.a().d();
                if (!ejwiVarD.g()) {
                    dvhv.c(dwvu.a, "Failed to convert MediaId to JSONObject.");
                    ejwiVarJ = ejud.a;
                    if (ejwiVarJ.g()) {
                        dvhv.c(a, "failed to convert MediaElement to JSONObject.");
                        return ejud.a;
                    }
                    jSONObject2.put("MEDIA_SOURCE", ejwiVarJ.c());
                    if (e() != null) {
                        jSONObject2.put("LOCAL_URI", e());
                    }
                    if (d().d() > 0) {
                        jSONObject2.put("THUMBNAIL", dvhy.f(d().I()));
                    }
                    jSONObject2.put("WIDTH", b());
                    jSONObject2.put("HEIGHT", a());
                    jSONObject2.put("MEDIA_DESCRIPTION", f());
                    return ejwi.j(jSONObject2);
                }
                jSONObject.put("MEDIA_ID", ejwiVarD.c());
            } else if (iOrdinal == 1) {
                dwvuVarC.c();
                jSONObject.put(VCardConstants.PROPERTY_URL, dwvuVarC.c());
            }
            ejwiVarJ = ejwi.j(jSONObject);
            if (ejwiVarJ.g()) {
            }
        } catch (JSONException e2) {
            dvhv.d(a, "Failed to convert MediaElement to JSONObject.", e2);
            return ejud.a;
        }
    }
}
