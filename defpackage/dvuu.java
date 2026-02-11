package defpackage;

import android.database.Cursor;
import com.android.vcard.VCardConstants;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.security.InvalidParameterException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dvuu {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Can't wrap try/catch for region: R(23:0|2|(1:(1:5)(2:6|7))(1:8)|9|(2:11|(2:13|(18:(1:(1:(1:18)(4:19|(1:21)|22|(1:24)(1:25)))(1:26))(1:27)|36|(4:38|(2:41|39)|121|42)|43|(1:45)|46|(1:48)|49|119|50|58|117|59|(2:62|60)|122|63|71|(5:73|(1:(3:(1:(1:79))(19:80|(1:82)|83|(1:85)|86|(1:88)|89|(1:91)|92|(1:94)(1:95)|96|(1:98)(1:99)|100|(1:102)|103|(1:105)|106|(1:108)|109)|113|114)(1:110))(1:111)|112|113|114)(2:115|116))(3:28|(1:30)(1:31)|32))(1:33))(1:34)|35|36|(0)|43|(0)|46|(0)|49|119|50|58|117|59|(1:60)|122|63|71|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x01bc, code lost:
    
        r6 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x01bd, code lost:
    
        defpackage.dvhv.g("MessageCursors", "Failed to deserialize active decoration ids.", r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0205, code lost:
    
        r6 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x020a, code lost:
    
        defpackage.dvhv.g("MessageCursors", "Failed to deserialize possible decorations.", r6);
     */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0367  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01ed A[Catch: IOException | ClassCastException | ClassNotFoundException -> 0x0205, ClassNotFoundException -> 0x0207, IOException -> 0x0209, LOOP:1: B:60:0x01e7->B:62:0x01ed, LOOP_END, TryCatch #5 {IOException | ClassCastException | ClassNotFoundException -> 0x0205, blocks: (B:59:0x01ca, B:60:0x01e7, B:62:0x01ed, B:63:0x01fb), top: B:117:0x01ca }] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0232  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static dwqw a(dwpx dwpxVar, Cursor cursor) throws IOException {
        int i;
        dwqo dwqoVarB;
        byte[] bArr;
        byte[] bArr2;
        byte[] bArr3;
        dwqv dwqvVar;
        dwqt dwqtVar;
        ekqh it;
        String[] strArr = dvwt.a;
        dwqk dwqkVarT = dwqw.t();
        dwqkVarT.j(cursor.getString(dvws.a(2)));
        int i2 = cursor.getInt(dvws.a(3));
        if (i2 == 0) {
            i = 1;
        } else {
            if (i2 != 1) {
                throw new InvalidParameterException("Invalid message type.");
            }
            i = 2;
        }
        dwnp dwnpVar = (dwnp) dwqkVarT;
        dwnpVar.e = i;
        dwqkVarT.k(dwqq.a(cursor.getInt(dvws.a(8))));
        dwqkVarT.n(cursor.getLong(dvws.a(6)));
        dwqkVarT.e(dwpxVar);
        dwqkVarT.c(cursor.getInt(dvws.a(10)));
        dwqkVarT.g(cursor.getInt(dvws.a(12)));
        HashMap mapC = c(cursor.getBlob(dvws.a(7)));
        if (mapC.containsKey("content_type")) {
            int iB = dwql.b(eonc.b((byte[]) mapC.get("content_type")));
            if (mapC.containsKey("message_content")) {
                int i3 = iB - 1;
                if (i3 != 0) {
                    if (i3 == 1) {
                        dwqkVarT.u(new String((byte[]) mapC.get("message_content")));
                    } else if (i3 == 2) {
                        dwns dwnsVar = new dwns();
                        dwnsVar.a = new String((byte[]) mapC.get("custom_message_content_type"));
                        dwnsVar.b((byte[]) mapC.get("message_content"));
                        dwqkVarT.s(dwnsVar.a());
                    } else if (i3 != 3) {
                        dwqkVarT.q();
                    } else {
                        HashMap mapG = dvhy.g((byte[]) mapC.get("message_content"));
                        if (mapG.isEmpty()) {
                            dvhv.c("MessageCursors", "Failed to deserialize RichText message content.");
                        }
                        ejwi ejwiVarC = dvvp.c(mapG);
                        if (ejwiVarC.g()) {
                            dwqkVarT.p((dwsa) ejwiVarC.c());
                        } else {
                            dwqoVarB = dwlc.b(evqs.b);
                        }
                    }
                    bArr = (byte[]) mapC.get("metadata");
                    if (bArr != null) {
                        ekgi ekgiVar = new ekgi();
                        for (Map.Entry entry : dvhy.h(bArr).entrySet()) {
                            ekgiVar.i((String) entry.getKey(), evqs.x((byte[]) entry.getValue()));
                        }
                        dwqkVarT.l(ekgiVar.c());
                    }
                    bArr2 = (byte[]) mapC.get("fallback");
                    if (bArr2 != null) {
                        dwqkVarT.f(new String(bArr2));
                    }
                    bArr3 = (byte[]) mapC.get("snippet");
                    if (bArr3 != null) {
                        dwqkVarT.o(new String(bArr3));
                    }
                    dwqkVarT.h(eonc.b((byte[]) mapC.get("intended_rendering_type")));
                    dwqkVarT.b(ekgb.n((ArrayList) dvhy.d((byte[]) mapC.get("ACTIVE_DECORATION_IDS"))));
                    ekgb ekgbVarB = dvib.b((ArrayList) dvhy.d((byte[]) mapC.get("POSSIBLE_DECORATIONS")), new ejvr() { // from class: dvuq
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.ejvr
                        public final Object apply(Object obj) {
                            ejwi ejwiVarJ;
                            ekgb ekgbVar;
                            ejwi ejwiVarJ2;
                            HashMap map = (HashMap) obj;
                            if (!map.containsKey("DECORATION_ID")) {
                                dvhv.c("MsgDecorCvtr", "Missing decoration id from Message Decoration.");
                                return ejud.a;
                            }
                            if (!map.containsKey("RENDER_CRITERIA")) {
                                dvhv.c("MsgDecorCvtr", "Missing render criteria from Message Decoration.");
                                return ejud.a;
                            }
                            if (!map.containsKey("CONTENT")) {
                                dvhv.c("MsgDecorCvtr", "Missing decoration content from Message Decoration.");
                                return ejud.a;
                            }
                            HashMap map2 = (HashMap) map.get("CONTENT");
                            if (!map2.containsKey(VCardConstants.PARAM_TYPE)) {
                                dvhv.c("MsgDecorCvtr", "Missing type from decoration content map.");
                                ejwiVarJ = ejud.a;
                            } else if (map2.containsKey("DECORATION_CONTENT")) {
                                ejwi ejwiVarJ3 = ((Integer) map2.get(VCardConstants.PARAM_TYPE)).intValue() == 0 ? ejwi.j(dwqx.a) : ejud.a;
                                if (ejwiVarJ3.g() && ejwiVarJ3.c() == dwqx.a) {
                                    HashMap map3 = (HashMap) map2.get("DECORATION_CONTENT");
                                    Object obj2 = map3.get("PROMPT_TEXT");
                                    if (obj2 == null) {
                                        dvhv.c("MsgDecorCvtr", "Prompt text missing from button prompt.");
                                        ejwiVarJ2 = ejud.a;
                                    } else {
                                        ejwi ejwiVarC2 = dvvp.c((HashMap) obj2);
                                        if (ejwiVarC2.g()) {
                                            dwmp dwmpVar = new dwmp();
                                            int i4 = ekgb.d;
                                            dwmpVar.a(ekoe.a);
                                            dwmpVar.a = (dwsa) ejwiVarC2.c();
                                            Object obj3 = map3.get("BUTTONS");
                                            if (obj3 == null) {
                                                dvhv.c("MsgDecorCvtr", "Error with button serialization.");
                                                ejwiVarJ2 = ejud.a;
                                            } else {
                                                dwmpVar.a(dvib.b((ArrayList) obj3, new ejvr() { // from class: dvuw
                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                    @Override // defpackage.ejvr
                                                    public final Object apply(Object obj4) {
                                                        return dvve.a((HashMap) obj4);
                                                    }
                                                }));
                                                dwsa dwsaVar = dwmpVar.a;
                                                if (dwsaVar == null || (ekgbVar = dwmpVar.b) == null) {
                                                    StringBuilder sb = new StringBuilder();
                                                    if (dwmpVar.a == null) {
                                                        sb.append(" promptText");
                                                    }
                                                    if (dwmpVar.b == null) {
                                                        sb.append(" buttons");
                                                    }
                                                    throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
                                                }
                                                ejwiVarJ2 = ejwi.j(new dwmq(dwsaVar, ekgbVar));
                                            }
                                        } else {
                                            dvhv.c("MsgDecorCvtr", "Unable to deserialize prompt text.");
                                            ejwiVarJ2 = ejud.a;
                                        }
                                    }
                                    if (ejwiVarJ2.g()) {
                                        ejwiVarJ = ejwi.j(new dwku((dwox) ejwiVarJ2.c()));
                                    } else {
                                        dvhv.c("MsgDecorCvtr", "Error with button prompt from decoration content map.");
                                        ejwiVarJ = ejud.a;
                                    }
                                } else {
                                    dvhv.c("MsgDecorCvtr", "Invalid type from decoration content map.");
                                    ejwiVarJ = ejud.a;
                                }
                            } else {
                                dvhv.c("MsgDecorCvtr", "Missing content from decoration content map.");
                                ejwiVarJ = ejud.a;
                            }
                            if (!ejwiVarJ.g()) {
                                dvhv.c("MsgDecorCvtr", "Error converting message content in Message Decoration.");
                                return ejud.a;
                            }
                            final int iIntValue = ((Integer) map.get("RENDER_CRITERIA")).intValue();
                            ejwi ejwiVarA = ekeh.e(dwra.values()).a(new ejwm() { // from class: dwqz
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.ejwm
                                public final boolean a(Object obj4) {
                                    return ((dwra) obj4).c == iIntValue;
                                }
                            });
                            if (!ejwiVarA.g()) {
                                dvhv.c("MsgDecorCvtr", "Error converting render criteria in Message Decoration.");
                            }
                            String str = (String) map.get("DECORATION_ID");
                            Object objC = ejwiVarJ.c();
                            if (str != null) {
                                return ejwi.j(new dwnr((dwra) ejwiVarA.c(), str, (dwqy) objC));
                            }
                            throw new NullPointerException("Null decorationId");
                        }
                    });
                    ejvr ejvrVar = new ejvr() { // from class: dvur
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.ejvr
                        public final Object apply(Object obj) {
                            return ((dwrb) obj).c();
                        }
                    };
                    ekgi ekgiVar2 = new ekgi();
                    it = ekgbVarB.iterator();
                    while (it.hasNext()) {
                        Object next = it.next();
                        ekgiVar2.i(ejvrVar.apply(next), (dwrb) next);
                    }
                    ((dwnp) dwqkVarT).d = ekgiVar2.c();
                    final int i4 = cursor.getInt(dvws.a(11));
                    dwqvVar = (dwqv) ekeh.e(dwqv.values()).a(new ejwm() { // from class: dwqu
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.ejwm
                        public final boolean a(Object obj) {
                            return ((dwqv) obj).f == i4;
                        }
                    }).f();
                    if (dwqvVar != null) {
                        throw new InvalidParameterException("Invalid ElementType.");
                    }
                    int iOrdinal = dwqvVar.ordinal();
                    if (iOrdinal == 0) {
                        dwqtVar = dwld.a;
                    } else {
                        if (iOrdinal != 1) {
                            if (iOrdinal == 2) {
                                HashMap mapG2 = dvhy.g((byte[]) mapC.get("overlay_header"));
                                dwqr dwqrVarK = dwqs.k();
                                dwqrVarK.k(((Integer) mapG2.get("time_to_live_sec")).intValue());
                                dwqrVarK.j(((Integer) mapG2.get("OVERLAY_STYLE")).intValue());
                                if (mapG2.containsKey("display_icon")) {
                                    dwqrVarK.d(evqs.x((byte[]) mapG2.get("display_icon")));
                                }
                                if (mapG2.containsKey("display_text")) {
                                    dwqrVarK.e((String) mapG2.get("display_text"));
                                }
                                if (mapG2.containsKey("dismiss_action")) {
                                    ejwi ejwiVarA = dvhx.a(dvhy.b(mapG2.get("dismiss_action")), new ejvr() { // from class: dvut
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // defpackage.ejvr
                                        public final Object apply(Object obj) {
                                            return dvua.a((HashMap) obj);
                                        }
                                    });
                                    dwjk dwjkVarF = dwjr.f();
                                    dwjkVarF.t();
                                    dwqrVarK.b((dwjr) ejwiVarA.e(dwjkVarF.a()));
                                }
                                if (mapG2.containsKey("overlay_expire_time")) {
                                    dwqrVarK.f(eonc.b((byte[]) mapG2.get("overlay_expire_time")));
                                }
                                ejwi ejwiVarA2 = mapG2.containsKey("overlay_lighter_icon") ? dvuo.a(dvhy.g((byte[]) mapG2.get("overlay_lighter_icon"))) : ejud.a;
                                if (ejwiVarA2.g()) {
                                    dwqrVarK.i((dwqf) ejwiVarA2.c());
                                } else {
                                    dwqrVarK.i(dwqf.g());
                                }
                                if (mapG2.containsKey("hide_snippet_in_conversation_list")) {
                                    dwqrVarK.h(((Boolean) mapG2.get("hide_snippet_in_conversation_list")).booleanValue());
                                }
                                if (mapG2.containsKey("hide_dismiss_button")) {
                                    dwqrVarK.g(((Boolean) mapG2.get("hide_dismiss_button")).booleanValue());
                                }
                                if (mapG2.containsKey("dismissible_by_tapping_outside")) {
                                    dwqrVarK.c(((Boolean) mapG2.get("dismissible_by_tapping_outside")).booleanValue());
                                }
                                dwnpVar.c = new dwlf(dwqrVarK.a());
                            } else if (iOrdinal == 3) {
                                dwqtVar = dwle.a;
                            }
                            dwnpVar.a = dvuk.b(12, cursor);
                            return dwqkVarT.a();
                        }
                        dwqtVar = dwlg.a;
                    }
                    dwnpVar.c = dwqtVar;
                    dwnpVar.a = dvuk.b(12, cursor);
                    return dwqkVarT.a();
                }
                byte[] bArr4 = (byte[]) mapC.get("message_content");
                dwqoVarB = dwlc.b(bArr4 != null ? evqs.x(bArr4) : evqs.b);
            } else {
                dwqoVarB = dwlc.b(evqs.b);
            }
        } else {
            dwqoVarB = dwlc.b(evqs.b);
        }
        dwnpVar.b = dwqoVarB;
        bArr = (byte[]) mapC.get("metadata");
        if (bArr != null) {
        }
        bArr2 = (byte[]) mapC.get("fallback");
        if (bArr2 != null) {
        }
        bArr3 = (byte[]) mapC.get("snippet");
        if (bArr3 != null) {
        }
        dwqkVarT.h(eonc.b((byte[]) mapC.get("intended_rendering_type")));
        dwqkVarT.b(ekgb.n((ArrayList) dvhy.d((byte[]) mapC.get("ACTIVE_DECORATION_IDS"))));
        ekgb ekgbVarB2 = dvib.b((ArrayList) dvhy.d((byte[]) mapC.get("POSSIBLE_DECORATIONS")), new ejvr() { // from class: dvuq
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                ejwi ejwiVarJ;
                ekgb ekgbVar;
                ejwi ejwiVarJ2;
                HashMap map = (HashMap) obj;
                if (!map.containsKey("DECORATION_ID")) {
                    dvhv.c("MsgDecorCvtr", "Missing decoration id from Message Decoration.");
                    return ejud.a;
                }
                if (!map.containsKey("RENDER_CRITERIA")) {
                    dvhv.c("MsgDecorCvtr", "Missing render criteria from Message Decoration.");
                    return ejud.a;
                }
                if (!map.containsKey("CONTENT")) {
                    dvhv.c("MsgDecorCvtr", "Missing decoration content from Message Decoration.");
                    return ejud.a;
                }
                HashMap map2 = (HashMap) map.get("CONTENT");
                if (!map2.containsKey(VCardConstants.PARAM_TYPE)) {
                    dvhv.c("MsgDecorCvtr", "Missing type from decoration content map.");
                    ejwiVarJ = ejud.a;
                } else if (map2.containsKey("DECORATION_CONTENT")) {
                    ejwi ejwiVarJ3 = ((Integer) map2.get(VCardConstants.PARAM_TYPE)).intValue() == 0 ? ejwi.j(dwqx.a) : ejud.a;
                    if (ejwiVarJ3.g() && ejwiVarJ3.c() == dwqx.a) {
                        HashMap map3 = (HashMap) map2.get("DECORATION_CONTENT");
                        Object obj2 = map3.get("PROMPT_TEXT");
                        if (obj2 == null) {
                            dvhv.c("MsgDecorCvtr", "Prompt text missing from button prompt.");
                            ejwiVarJ2 = ejud.a;
                        } else {
                            ejwi ejwiVarC2 = dvvp.c((HashMap) obj2);
                            if (ejwiVarC2.g()) {
                                dwmp dwmpVar = new dwmp();
                                int i42 = ekgb.d;
                                dwmpVar.a(ekoe.a);
                                dwmpVar.a = (dwsa) ejwiVarC2.c();
                                Object obj3 = map3.get("BUTTONS");
                                if (obj3 == null) {
                                    dvhv.c("MsgDecorCvtr", "Error with button serialization.");
                                    ejwiVarJ2 = ejud.a;
                                } else {
                                    dwmpVar.a(dvib.b((ArrayList) obj3, new ejvr() { // from class: dvuw
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // defpackage.ejvr
                                        public final Object apply(Object obj4) {
                                            return dvve.a((HashMap) obj4);
                                        }
                                    }));
                                    dwsa dwsaVar = dwmpVar.a;
                                    if (dwsaVar == null || (ekgbVar = dwmpVar.b) == null) {
                                        StringBuilder sb = new StringBuilder();
                                        if (dwmpVar.a == null) {
                                            sb.append(" promptText");
                                        }
                                        if (dwmpVar.b == null) {
                                            sb.append(" buttons");
                                        }
                                        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
                                    }
                                    ejwiVarJ2 = ejwi.j(new dwmq(dwsaVar, ekgbVar));
                                }
                            } else {
                                dvhv.c("MsgDecorCvtr", "Unable to deserialize prompt text.");
                                ejwiVarJ2 = ejud.a;
                            }
                        }
                        if (ejwiVarJ2.g()) {
                            ejwiVarJ = ejwi.j(new dwku((dwox) ejwiVarJ2.c()));
                        } else {
                            dvhv.c("MsgDecorCvtr", "Error with button prompt from decoration content map.");
                            ejwiVarJ = ejud.a;
                        }
                    } else {
                        dvhv.c("MsgDecorCvtr", "Invalid type from decoration content map.");
                        ejwiVarJ = ejud.a;
                    }
                } else {
                    dvhv.c("MsgDecorCvtr", "Missing content from decoration content map.");
                    ejwiVarJ = ejud.a;
                }
                if (!ejwiVarJ.g()) {
                    dvhv.c("MsgDecorCvtr", "Error converting message content in Message Decoration.");
                    return ejud.a;
                }
                final int iIntValue = ((Integer) map.get("RENDER_CRITERIA")).intValue();
                ejwi ejwiVarA3 = ekeh.e(dwra.values()).a(new ejwm() { // from class: dwqz
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejwm
                    public final boolean a(Object obj4) {
                        return ((dwra) obj4).c == iIntValue;
                    }
                });
                if (!ejwiVarA3.g()) {
                    dvhv.c("MsgDecorCvtr", "Error converting render criteria in Message Decoration.");
                }
                String str = (String) map.get("DECORATION_ID");
                Object objC = ejwiVarJ.c();
                if (str != null) {
                    return ejwi.j(new dwnr((dwra) ejwiVarA3.c(), str, (dwqy) objC));
                }
                throw new NullPointerException("Null decorationId");
            }
        });
        ejvr ejvrVar2 = new ejvr() { // from class: dvur
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                return ((dwrb) obj).c();
            }
        };
        ekgi ekgiVar22 = new ekgi();
        it = ekgbVarB2.iterator();
        while (it.hasNext()) {
        }
        ((dwnp) dwqkVarT).d = ekgiVar22.c();
        final int i42 = cursor.getInt(dvws.a(11));
        dwqvVar = (dwqv) ekeh.e(dwqv.values()).a(new ejwm() { // from class: dwqu
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejwm
            public final boolean a(Object obj) {
                return ((dwqv) obj).f == i42;
            }
        }).f();
        if (dwqvVar != null) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static HashMap b(dwqw dwqwVar) {
        byte[] bArrI;
        HashMap map = new HashMap();
        map.put("content_type", eonc.i(dwqwVar.h().a() - 1));
        int iA = dwqwVar.h().a() - 1;
        if (iA == 0) {
            map.put("message_content", dwqwVar.h().e().I());
        } else if (iA == 1) {
            map.put("message_content", dvhz.b(dwqwVar.h().d()));
        } else if (iA == 2) {
            map.put("message_content", ((dwnt) dwqwVar.h().b()).b);
            map.put("custom_message_content_type", dvhz.b(((dwnt) dwqwVar.h().b()).a));
        } else if (iA == 3) {
            map.put("message_content", dvhy.i(dvvp.d(dwqwVar.h().c())));
        }
        if (!dwqwVar.o().isEmpty()) {
            HashMap map2 = new HashMap(dwqwVar.o());
            try {
                HashMap map3 = new HashMap();
                for (Map.Entry entry : map2.entrySet()) {
                    map3.put((String) entry.getKey(), ((evqs) entry.getValue()).I());
                }
                bArrI = dvhy.i(map3);
            } catch (IOException e) {
                dvhv.d("MessageCursors", "Failed to serialize message metadata.", e);
                bArrI = new byte[0];
            }
            map.put("metadata", bArrI);
        }
        ejwi ejwiVarK = dwqwVar.k();
        if (ejwiVarK.g()) {
            map.put("fallback", dvhz.b((String) ejwiVarK.c()));
        }
        ejwi ejwiVarM = dwqwVar.m();
        if (ejwiVarM.g()) {
            map.put("snippet", dvhz.b((String) ejwiVarM.c()));
        }
        dwqt dwqtVarJ = dwqwVar.j();
        if (dwqtVarJ.a().ordinal() == 2) {
            dwqs dwqsVarB = dwqtVarJ.b();
            HashMap map4 = new HashMap();
            dwnv dwnvVar = (dwnv) dwqsVarB;
            map4.put("time_to_live_sec", Integer.valueOf(dwnvVar.e));
            map4.put("OVERLAY_STYLE", Integer.valueOf(dwnvVar.j));
            ejwi ejwiVar = dwnvVar.a;
            if (ejwiVar.g()) {
                map4.put("dismiss_action", dvua.b((dwjr) ejwiVar.c()));
            }
            ejwi ejwiVar2 = dwnvVar.b;
            if (ejwiVar2.g()) {
                map4.put("display_icon", ((evqs) ejwiVar2.c()).I());
            }
            ejwi ejwiVar3 = dwnvVar.d;
            if (ejwiVar3.g()) {
                map4.put("display_text", ejwiVar3.c());
            }
            ejwi ejwiVar4 = dwnvVar.c;
            if (ejwiVar4.g()) {
                map4.put("overlay_lighter_icon", dvhy.i(dvuo.b((dwqf) ejwiVar4.c())));
            }
            ejwi ejwiVar5 = dwnvVar.i;
            if (ejwiVar5.g()) {
                map4.put("overlay_expire_time", eonc.i(((Integer) ejwiVar5.c()).intValue()));
            }
            map4.put("hide_snippet_in_conversation_list", Boolean.valueOf(dwnvVar.f));
            map4.put("hide_dismiss_button", Boolean.valueOf(dwnvVar.g));
            map4.put("dismissible_by_tapping_outside", Boolean.valueOf(dwnvVar.h));
            map.put("overlay_header", dvhy.i(map4));
        }
        map.put("intended_rendering_type", eonc.i(dwqwVar.c()));
        map.put("ACTIVE_DECORATION_IDS", dvhy.i(new ArrayList(dwqwVar.n())));
        map.put("POSSIBLE_DECORATIONS", dvhy.i(dvib.d(dwqwVar.p().values(), new ejvr() { // from class: dvus
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                dwrb dwrbVar = (dwrb) obj;
                HashMap map5 = new HashMap();
                map5.put("DECORATION_ID", dwrbVar.c());
                map5.put("RENDER_CRITERIA", Integer.valueOf(dwrbVar.b().c));
                dwqy dwqyVarA = dwrbVar.a();
                HashMap map6 = new HashMap();
                map6.put(VCardConstants.PARAM_TYPE, 0);
                dwqx dwqxVar = dwqx.a;
                if (dwqxVar.equals(dwqxVar)) {
                    dwox dwoxVar = ((dwku) dwqyVarA).a;
                    HashMap map7 = new HashMap();
                    dwmq dwmqVar = (dwmq) dwoxVar;
                    map7.put("PROMPT_TEXT", dvvp.d(dwmqVar.a));
                    map7.put("BUTTONS", dvib.d(dwmqVar.b, new ejvr() { // from class: dvuv
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.ejvr
                        public final Object apply(Object obj2) {
                            return dvve.b((dwrh) obj2);
                        }
                    }));
                    map6.put("DECORATION_CONTENT", map7);
                }
                map5.put("CONTENT", map6);
                return map5;
            }
        })));
        return map;
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[INVOKE, MOVE_EXCEPTION, INVOKE, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static HashMap c(byte[] bArr) throws IOException {
        try {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
            try {
                ObjectInputStream objectInputStream = new ObjectInputStream(byteArrayInputStream);
                try {
                    HashMap map = (HashMap) objectInputStream.readObject();
                    objectInputStream.close();
                    byteArrayInputStream.close();
                    return map;
                } finally {
                }
            } catch (Throwable th) {
                try {
                    byteArrayInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException | ClassNotFoundException e) {
            dvhv.d("MessageCursors", "Error loading message profile.", e);
            return new HashMap();
        }
    }
}
