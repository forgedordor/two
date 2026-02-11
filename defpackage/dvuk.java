package defpackage;

import android.content.ContentValues;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.util.Base64;
import com.android.vcard.VCardConstants;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dvuk {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static ContentValues a(dwpf dwpfVar) {
        byte[] bArrI;
        ejwi ejwiVarJ;
        ContentValues contentValues = new ContentValues();
        dwmw dwmwVar = (dwmw) dwpfVar;
        dwpk dwpkVar = dwmwVar.a;
        contentValues.put("lighter_id_type", Integer.valueOf(dwpkVar.b().f));
        contentValues.put("lighter_id_id", dwpkVar.d());
        contentValues.put("lighter_id_normalized_id", dwpkVar.b() == dwpj.EMAIL ? dvhq.a(dwpkVar.d()) : dwpkVar.d());
        contentValues.put("lighter_handler_id", (String) dwpkVar.c().f());
        contentValues.put("lighter_id_app_name", dwpkVar.e());
        HashMap map = new HashMap();
        map.put("expiration_time_ms", Long.valueOf(dwmwVar.g));
        map.put("image_stale", Boolean.valueOf(dwmwVar.f));
        map.put("server_timestamp_us", Long.valueOf(dwmwVar.l));
        ejwi ejwiVar = dwmwVar.b;
        if (ejwiVar.g()) {
            map.put("name", ejwiVar.c());
        }
        ejwi ejwiVar2 = dwmwVar.d;
        if (ejwiVar2.g()) {
            map.put("image_url", ejwiVar2.c());
        }
        ejwi ejwiVar3 = dwmwVar.e;
        if (ejwiVar3.g()) {
            map.put("image", dvhy.j((Bitmap) ejwiVar3.c()));
        }
        ekgb ekgbVar = dwmwVar.h;
        if (!ekgbVar.isEmpty()) {
            map.put("menu_items", dvib.d(ekgbVar, new ejvr() { // from class: dvuj
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.ejvr
                public final Object apply(Object obj) {
                    dwqh dwqhVar = (dwqh) obj;
                    HashMap map2 = new HashMap();
                    map2.put("MENU_NAME", dwqhVar.c());
                    map2.put("ACTION", dvua.b(dwqhVar.a()));
                    if (dwqhVar.b().g()) {
                        map2.put("ICON", Base64.encodeToString((byte[]) dwqhVar.b().c(), 2));
                    }
                    return map2;
                }
            }));
        }
        ejwi ejwiVar4 = dwmwVar.j;
        if (ejwiVar4.g()) {
            Object objC = ejwiVar4.c();
            HashMap map2 = new HashMap();
            map2.put(VCardConstants.PARAM_TYPE, 1);
            map2.put("CONTENT", dvvp.d(((dwsc) objC).a()));
            try {
                ejwiVarJ = ejwi.j(dvhy.i(map2));
            } catch (IOException e) {
                dvhv.d("SerRichTextModel", "Failed to serialize contact properties.", e);
                ejwiVarJ = ejud.a;
            }
            if (ejwiVarJ.g()) {
                map.put("custom_view_content_type", 1);
                map.put("custom_view_content", ejwiVarJ.c());
            }
        }
        ekgb ekgbVar2 = dwmwVar.i;
        if (!ekgbVar2.isEmpty()) {
            map.put("toolbar_buttons", dvib.d(ekgbVar2, new ejvr() { // from class: dvuj
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.ejvr
                public final Object apply(Object obj) {
                    dwqh dwqhVar = (dwqh) obj;
                    HashMap map22 = new HashMap();
                    map22.put("MENU_NAME", dwqhVar.c());
                    map22.put("ACTION", dvua.b(dwqhVar.a()));
                    if (dwqhVar.b().g()) {
                        map22.put("ICON", Base64.encodeToString((byte[]) dwqhVar.b().c(), 2));
                    }
                    return map22;
                }
            }));
        }
        ejwi ejwiVar5 = dwmwVar.k;
        if (ejwiVar5.g()) {
            Object objC2 = ejwiVar5.c();
            HashMap map3 = new HashMap();
            dwqj dwqjVar = (dwqj) objC2;
            map3.put("BADGE", Integer.valueOf(dwqjVar.a()));
            map3.put("PROFILE_LABEL_STYLE", Integer.valueOf(dwqjVar.b()));
            map.put("ui_configurations", map3);
        }
        try {
            bArrI = dvhy.i(map);
        } catch (IOException e2) {
            dvhv.d("ContactCursors", "Failed to serialize contact properties.", e2);
            bArrI = new byte[0];
        }
        contentValues.put("contact_properties", bArrI);
        return contentValues;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static dwpk b(int i, Cursor cursor) {
        dwip dwipVar = new dwip();
        dwipVar.c(cursor.getString(dvwl.a(3) + i));
        dwipVar.d(cursor.getString(dvwl.a(5) + i));
        dwipVar.e(dwpj.a(cursor.getInt(dvwl.a(2) + i)));
        String string = cursor.getString(i + dvwl.a(4));
        if (string != null) {
            dwipVar.b(string);
        }
        return dwipVar.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r3v1, resolved type: dwpe */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00f4  */
    /* JADX WARN: Type inference failed for: r5v26, types: [dwpy, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ejwi c(Cursor cursor) {
        ejwi ejwiVarJ;
        Bitmap bitmapA;
        ejwi ejwiVarJ2;
        if (cursor.getPosition() == -1 && !cursor.moveToFirst()) {
            return ejud.a;
        }
        dwpe dwpeVarK = dwpf.k();
        dwpeVarK.c(b(0, cursor));
        HashMap mapG = dvhy.g(cursor.getBlob(dvwl.a(6)));
        if (mapG.containsKey("expiration_time_ms")) {
            dwpeVarK.e(((Long) mapG.get("expiration_time_ms")).longValue());
        } else {
            dwpeVarK.e(-1L);
        }
        if (mapG.containsKey("name")) {
            dwpeVarK.k((String) mapG.get("name"));
        }
        if (mapG.containsKey("image_url")) {
            dwpeVarK.g((String) mapG.get("image_url"));
        }
        if (mapG.containsKey("image_stale")) {
            dwpeVarK.h(((Boolean) mapG.get("image_stale")).booleanValue());
        }
        if (mapG.containsKey("custom_view_content") && ((Integer) mapG.get("custom_view_content_type")).intValue() == 1) {
            byte[] bArr = (byte[]) mapG.get("custom_view_content");
            if (bArr == null || bArr.length == 0) {
                ejwiVarJ2 = ejud.a;
            } else {
                HashMap mapG2 = dvhy.g(bArr);
                if (mapG2.containsKey(VCardConstants.PARAM_TYPE) && ((Integer) mapG2.get(VCardConstants.PARAM_TYPE)).intValue() == 1) {
                    ejwi ejwiVarB = dvhy.b(mapG2.get("CONTENT"));
                    if (ejwiVarB.g()) {
                        ejwi ejwiVarC = dvvp.c((HashMap) ejwiVarB.c());
                        if (ejwiVarC.g()) {
                            dwoe dwoeVar = new dwoe();
                            dwoeVar.a = (dwsa) ejwiVarC.c();
                            ejwiVarJ2 = ejwi.j(dwoeVar.a());
                        } else {
                            ejwiVarJ2 = ejud.a;
                        }
                    }
                } else {
                    ejwiVarJ2 = ejud.a;
                }
            }
            if (ejwiVarJ2.g()) {
                dwpeVarK.d(ejwiVarJ2.c());
            }
        }
        dwpeVarK.j(d(mapG, "menu_items").g());
        dwpeVarK.m(d(mapG, "toolbar_buttons").g());
        if (mapG.containsKey("image") && (bitmapA = dvhy.a((byte[]) mapG.get("image"))) != null) {
            dwpeVarK.f(bitmapA);
        }
        if (mapG.containsKey("ui_configurations")) {
            try {
                HashMap map = (HashMap) mapG.get("ui_configurations");
                try {
                    dwnn dwnnVar = new dwnn();
                    dwnnVar.b(0);
                    dwnnVar.c(0);
                    if (map.containsKey("BADGE")) {
                        dwnnVar.b(((Integer) map.get("BADGE")).intValue());
                    }
                    if (map.containsKey("PROFILE_LABEL_STYLE")) {
                        dwnnVar.c(((Integer) map.get("PROFILE_LABEL_STYLE")).intValue());
                    }
                    ejwiVarJ = ejwi.j(dwnnVar.a());
                } catch (ClassCastException unused) {
                    dvhv.c("ContactCursors", "Failed to de-serialize UI configurations properties.");
                    ejwiVarJ = ejud.a;
                }
                if (ejwiVarJ.g()) {
                    dwpeVarK.i((dwqj) ejwiVarJ.c());
                }
            } catch (ClassCastException unused2) {
                dvhv.c("ContactCursors", "Failed to de-serialize UI configurations map.");
            }
        }
        if (mapG.containsKey("server_timestamp_us")) {
            dwpeVarK.l(((Long) mapG.get("server_timestamp_us")).longValue());
        }
        return ejwi.j(dwpeVarK.a());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static ekfw d(HashMap map, String str) {
        ArrayList arrayList;
        ejwi ejwiVarJ;
        int i = ekgb.d;
        ekfw ekfwVar = new ekfw();
        if (map.containsKey(str)) {
            try {
                arrayList = (ArrayList) map.get(str);
            } catch (ClassCastException e) {
                dvhv.d("ContactCursors", "Failed to deserialize ".concat(str), e);
                arrayList = new ArrayList();
            }
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                Map map2 = (Map) arrayList.get(i2);
                if (map2.containsKey("ACTION") && map2.containsKey("MENU_NAME")) {
                    dwnl dwnlVar = new dwnl();
                    dwnlVar.c((String) map2.get("MENU_NAME"));
                    ejwi ejwiVarA = dvhx.a(dvhy.b(map2.get("ACTION")), new ejvr() { // from class: dvup
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.ejvr
                        public final Object apply(Object obj) {
                            return dvua.a((HashMap) obj);
                        }
                    });
                    if (ejwiVarA.g()) {
                        dwnlVar.a = (dwjr) ejwiVarA.c();
                        if (map2.containsKey("ICON")) {
                            dwnlVar.b(Base64.decode((String) map2.get("ICON"), 2));
                        }
                        ejwiVarJ = ejwi.j(dwnlVar.a());
                    } else {
                        dvhv.c("MenuItemConv", "Parse Action failed.");
                        ejwiVarJ = ejud.a;
                    }
                } else {
                    dvhv.c("MenuItemConv", "Missing necessary properties.");
                    ejwiVarJ = ejud.a;
                }
                if (ejwiVarJ.g()) {
                    ekfwVar.h(ejwiVarJ.c());
                }
            }
        }
        return ekfwVar;
    }
}
