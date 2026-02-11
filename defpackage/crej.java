package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.datatypes.MessageIdType;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class crej {
    private static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/util/p2p/common/SmartSuggestionTypesFlags");
    private final fcsu b;
    private final Map c;
    private final fctc d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public crej(fcsu fcsuVar, fcsu fcsuVar2, Map map) {
        fcsuVar.getClass();
        fcsuVar2.getClass();
        this.b = fcsuVar;
        this.c = map;
        this.d = fctd.a(new fdae() { // from class: creg
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                String str = (String) crbf.m.e();
                str.getClass();
                Set setM = crej.m(str);
                String str2 = (String) crbf.n.e();
                str2.getClass();
                return new creh(setM, crej.m(str2));
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0078 A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Set m(String str) {
        HashSet hashSet = new HashSet();
        for (String str2 : cssr.c(str)) {
            str2.getClass();
            if (str2.length() > 0) {
                try {
                    List listI = ejxk.b(':').i(str2);
                    char c = 0;
                    String str3 = (String) listI.get(0);
                    if (listI.size() > 1) {
                        Object obj = listI.get(1);
                        obj.getClass();
                        String str4 = (String) obj;
                        int iHashCode = str4.hashCode();
                        if (iHashCode == 2044801) {
                            if (str4.equals("BOTH")) {
                                c = 1;
                            }
                            if (c != 0) {
                            }
                        } else if (iHashCode != 433141802) {
                            c = (iHashCode == 2013139542 && str4.equals("DEVICE")) ? (char) 2 : (char) 65535;
                            if (c != 0 && c != 1 && c != 2) {
                                throw new IllegalArgumentException();
                            }
                        } else {
                            if (!str4.equals("UNKNOWN")) {
                            }
                            if (c != 0) {
                                throw new IllegalArgumentException();
                            }
                        }
                    }
                    str3.getClass();
                    ezan ezanVarC = ezan.c(str3);
                    if (ezanVarC == ezan.UNKNOWN_SUGGESTION_TYPE) {
                        throw new IllegalArgumentException("Unknown Suggestion Type found");
                    }
                    hashSet.add(ezanVarC);
                } catch (IllegalArgumentException e) {
                    ekrw ekrwVarI = a.i();
                    ekrwVarI.X(eksq.a, "Bugle");
                    ((ekrd) ((ekrd) ekrwVarI).g(e).h("com/google/android/apps/messaging/shared/util/p2p/common/SmartSuggestionTypesFlags", "parseSuggestionTypes", 182, "SmartSuggestionTypesFlags.kt")).t("SmartSuggestionConfigUtils: Unknown suggestion type %s", str2);
                }
            }
        }
        return hashSet;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final creh a() {
        return (creh) this.d.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r10v5, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x009b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0086 -> B:24:0x008c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(MessageIdType messageIdType, emig emigVar, fcxy fcxyVar) throws Throwable {
        crei creiVar;
        emig emigVar2;
        Iterator it;
        css cssVar;
        if (fcxyVar instanceof crei) {
            creiVar = (crei) fcxyVar;
            int i = creiVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                creiVar.d = i - Integer.MIN_VALUE;
            } else {
                creiVar = new crei(this, fcxyVar);
            }
        }
        Object obj = creiVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = creiVar.d;
        if (i2 == 0) {
            fctl.b(obj);
            css cssVar2 = new css(c(emigVar));
            emigVar2 = emigVar;
            it = ((ekgp) this.c).entrySet().iterator();
            cssVar = cssVar2;
            if (it.hasNext()) {
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ezan ezanVar = creiVar.g;
            Object obj2 = creiVar.a;
            cssVar = creiVar.h;
            emig emigVar3 = creiVar.f;
            MessageIdType messageIdType2 = creiVar.e;
            fctl.b(obj);
            Iterator it2 = obj2;
            if (((Boolean) obj).booleanValue()) {
                cssVar.remove(ezanVar);
            }
            emigVar2 = emigVar3;
            messageIdType = messageIdType2;
            it = it2;
            if (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                ezan ezanVar2 = (ezan) entry.getKey();
                creo creoVar = (creo) entry.getValue();
                boolean z = emigVar2 == emig.REPLY;
                creiVar.e = messageIdType;
                creiVar.f = emigVar2;
                creiVar.h = cssVar;
                creiVar.a = it;
                creiVar.g = ezanVar2;
                creiVar.d = 1;
                Object objA = creoVar.a(messageIdType, z, creiVar);
                if (objA == fcylVar) {
                    return fcylVar;
                }
                messageIdType2 = messageIdType;
                ezanVar = ezanVar2;
                emigVar3 = emigVar2;
                obj = objA;
                it2 = it;
                if (((Boolean) obj).booleanValue()) {
                }
                emigVar2 = emigVar3;
                messageIdType = messageIdType2;
                it = it2;
                if (it.hasNext()) {
                    return cssVar;
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Set c(emig emigVar) {
        emigVar.getClass();
        Set set = emigVar == emig.REPLY ? a().a : a().b;
        return (!((Boolean) ((cczi) crbf.bE.get()).e()).booleanValue() || ((crqx) this.b.b()).m()) ? set : fcva.at(set, bbfa.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean d() {
        return l(ezan.CALENDAR);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean e() {
        return l(ezan.DUO_CALL);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean f() {
        return ((crqx) this.b.b()).o() && l(ezan.EMOTION);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean g() {
        return l(ezan.GIF);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean h() {
        return l(ezan.LOCATION);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean i() {
        return l(ezan.RECENT_IMAGE);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean j() {
        return l(ezan.RECORD_VOICE_MESSAGE);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean k() {
        return l(ezan.STARRING);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean l(ezan ezanVar) {
        return a().a.contains(ezanVar) || a().b.contains(ezanVar);
    }
}
