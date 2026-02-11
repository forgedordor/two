package defpackage;

import android.net.Uri;
import com.google.android.apps.messaging.shared.api.messaging.MessageId;
import com.google.android.apps.messaging.shared.api.messaging.conversation.penpal.PenpalBotConversationId;
import com.google.android.apps.messaging.shared.conversation.draft.EditingData;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class wyt extends fcyz implements fdat {
    int a;
    final /* synthetic */ vvw b;
    final /* synthetic */ vwv c;
    final /* synthetic */ wyy d;
    final /* synthetic */ vwk e;
    final /* synthetic */ fhaz f;
    final /* synthetic */ vto g;
    Object h;
    Object i;
    Object j;
    Object k;
    Object l;
    Object m;
    Object n;
    int o;
    private /* synthetic */ Object p;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wyt(fcxy fcxyVar, vvw vvwVar, vwv vwvVar, wyy wyyVar, vwk vwkVar, fhaz fhazVar, vto vtoVar) {
        super(2, fcxyVar);
        this.b = vvwVar;
        this.c = vwvVar;
        this.d = wyyVar;
        this.e = vwkVar;
        this.f = fhazVar;
        this.g = vtoVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((wyt) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0156, code lost:
    
        if (r2 != r0) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x015e, code lost:
    
        if (((java.lang.Boolean) r2).booleanValue() == false) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0175, code lost:
    
        if (r3 != r0) goto L65;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0289 A[Catch: all -> 0x005a, ajlf -> 0x005f, LOOP:3: B:113:0x0283->B:115:0x0289, LOOP_END, TryCatch #1 {ajlf -> 0x005f, blocks: (B:124:0x02e9, B:14:0x004b, B:112:0x0270, B:113:0x0283, B:115:0x0289, B:116:0x0295, B:118:0x02a5, B:120:0x02ac), top: B:206:0x004b }] */
    /* JADX WARN: Removed duplicated region for block: B:118:0x02a5 A[Catch: all -> 0x005a, ajlf -> 0x005f, TryCatch #1 {ajlf -> 0x005f, blocks: (B:124:0x02e9, B:14:0x004b, B:112:0x0270, B:113:0x0283, B:115:0x0289, B:116:0x0295, B:118:0x02a5, B:120:0x02ac), top: B:206:0x004b }] */
    /* JADX WARN: Removed duplicated region for block: B:119:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x02e5  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x02e7  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0306 A[Catch: all -> 0x005a, TryCatch #4 {all -> 0x005a, blocks: (B:124:0x02e9, B:125:0x02eb, B:129:0x02f2, B:130:0x0300, B:132:0x0306, B:134:0x0310, B:137:0x0316, B:138:0x031a, B:140:0x0324, B:141:0x0331, B:143:0x0337, B:145:0x0349, B:148:0x034f, B:151:0x0358, B:152:0x035c, B:153:0x0375, B:155:0x037b, B:157:0x0391, B:158:0x039e, B:159:0x03ad, B:160:0x03ae, B:163:0x03bc, B:164:0x03c7, B:167:0x03eb, B:168:0x0416, B:14:0x004b, B:112:0x0270, B:113:0x0283, B:115:0x0289, B:116:0x0295, B:118:0x02a5, B:120:0x02ac), top: B:206:0x004b }] */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0324 A[Catch: all -> 0x005a, TryCatch #4 {all -> 0x005a, blocks: (B:124:0x02e9, B:125:0x02eb, B:129:0x02f2, B:130:0x0300, B:132:0x0306, B:134:0x0310, B:137:0x0316, B:138:0x031a, B:140:0x0324, B:141:0x0331, B:143:0x0337, B:145:0x0349, B:148:0x034f, B:151:0x0358, B:152:0x035c, B:153:0x0375, B:155:0x037b, B:157:0x0391, B:158:0x039e, B:159:0x03ad, B:160:0x03ae, B:163:0x03bc, B:164:0x03c7, B:167:0x03eb, B:168:0x0416, B:14:0x004b, B:112:0x0270, B:113:0x0283, B:115:0x0289, B:116:0x0295, B:118:0x02a5, B:120:0x02ac), top: B:206:0x004b }] */
    /* JADX WARN: Removed duplicated region for block: B:167:0x03eb A[Catch: all -> 0x005a, TRY_ENTER, TryCatch #4 {all -> 0x005a, blocks: (B:124:0x02e9, B:125:0x02eb, B:129:0x02f2, B:130:0x0300, B:132:0x0306, B:134:0x0310, B:137:0x0316, B:138:0x031a, B:140:0x0324, B:141:0x0331, B:143:0x0337, B:145:0x0349, B:148:0x034f, B:151:0x0358, B:152:0x035c, B:153:0x0375, B:155:0x037b, B:157:0x0391, B:158:0x039e, B:159:0x03ad, B:160:0x03ae, B:163:0x03bc, B:164:0x03c7, B:167:0x03eb, B:168:0x0416, B:14:0x004b, B:112:0x0270, B:113:0x0283, B:115:0x0289, B:116:0x0295, B:118:0x02a5, B:120:0x02ac), top: B:206:0x004b }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01a6 A[Catch: wmt -> 0x0075, all -> 0x0099, PHI: r2 r3 r4 r14
      0x01a6: PHI (r2v42 java.util.ArrayList) = (r2v69 java.util.ArrayList), (r2v70 java.util.ArrayList) binds: [B:74:0x01a2, B:22:0x0071] A[DONT_GENERATE, DONT_INLINE]
      0x01a6: PHI (r3v17 java.lang.String) = (r3v12 java.lang.String), (r3v27 java.lang.String) binds: [B:74:0x01a2, B:22:0x0071] A[DONT_GENERATE, DONT_INLINE]
      0x01a6: PHI (r4v14 java.lang.Object) = (r4v13 java.lang.Object), (r4v26 java.lang.Object) binds: [B:74:0x01a2, B:22:0x0071] A[DONT_GENERATE, DONT_INLINE]
      0x01a6: PHI (r14v12 java.io.Closeable) = (r14v9 java.io.Closeable), (r14v23 java.io.Closeable) binds: [B:74:0x01a2, B:22:0x0071] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #5 {wmt -> 0x0075, blocks: (B:21:0x006e, B:76:0x01a6, B:73:0x0189), top: B:208:0x000d, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01b0 A[Catch: all -> 0x0099, TryCatch #2 {all -> 0x0099, blocks: (B:9:0x0029, B:170:0x0418, B:172:0x041c, B:189:0x043f, B:183:0x042e, B:184:0x0435, B:191:0x0449, B:192:0x045b, B:21:0x006e, B:76:0x01a6, B:77:0x01a8, B:79:0x01b0, B:81:0x01b4, B:83:0x01b8, B:86:0x01be, B:93:0x01cc, B:95:0x01eb, B:99:0x0206, B:102:0x020b, B:103:0x021e, B:105:0x0225, B:106:0x023b, B:109:0x0245, B:94:0x01e9, B:193:0x045c, B:195:0x0464, B:198:0x046f, B:26:0x0081, B:65:0x0177, B:68:0x0180, B:73:0x0189, B:29:0x0091, B:59:0x0158, B:61:0x0160, B:63:0x0169, B:34:0x00a9, B:35:0x00f5, B:37:0x00fb, B:39:0x0105, B:42:0x010b, B:43:0x010f, B:45:0x0119, B:48:0x0123, B:50:0x0129, B:52:0x012d, B:55:0x0134, B:57:0x0148), top: B:208:0x000d, inners: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01b8 A[Catch: all -> 0x0099, TryCatch #2 {all -> 0x0099, blocks: (B:9:0x0029, B:170:0x0418, B:172:0x041c, B:189:0x043f, B:183:0x042e, B:184:0x0435, B:191:0x0449, B:192:0x045b, B:21:0x006e, B:76:0x01a6, B:77:0x01a8, B:79:0x01b0, B:81:0x01b4, B:83:0x01b8, B:86:0x01be, B:93:0x01cc, B:95:0x01eb, B:99:0x0206, B:102:0x020b, B:103:0x021e, B:105:0x0225, B:106:0x023b, B:109:0x0245, B:94:0x01e9, B:193:0x045c, B:195:0x0464, B:198:0x046f, B:26:0x0081, B:65:0x0177, B:68:0x0180, B:73:0x0189, B:29:0x0091, B:59:0x0158, B:61:0x0160, B:63:0x0169, B:34:0x00a9, B:35:0x00f5, B:37:0x00fb, B:39:0x0105, B:42:0x010b, B:43:0x010f, B:45:0x0119, B:48:0x0123, B:50:0x0129, B:52:0x012d, B:55:0x0134, B:57:0x0148), top: B:208:0x000d, inners: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01be A[Catch: all -> 0x0099, TryCatch #2 {all -> 0x0099, blocks: (B:9:0x0029, B:170:0x0418, B:172:0x041c, B:189:0x043f, B:183:0x042e, B:184:0x0435, B:191:0x0449, B:192:0x045b, B:21:0x006e, B:76:0x01a6, B:77:0x01a8, B:79:0x01b0, B:81:0x01b4, B:83:0x01b8, B:86:0x01be, B:93:0x01cc, B:95:0x01eb, B:99:0x0206, B:102:0x020b, B:103:0x021e, B:105:0x0225, B:106:0x023b, B:109:0x0245, B:94:0x01e9, B:193:0x045c, B:195:0x0464, B:198:0x046f, B:26:0x0081, B:65:0x0177, B:68:0x0180, B:73:0x0189, B:29:0x0091, B:59:0x0158, B:61:0x0160, B:63:0x0169, B:34:0x00a9, B:35:0x00f5, B:37:0x00fb, B:39:0x0105, B:42:0x010b, B:43:0x010f, B:45:0x0119, B:48:0x0123, B:50:0x0129, B:52:0x012d, B:55:0x0134, B:57:0x0148), top: B:208:0x000d, inners: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01cc A[Catch: all -> 0x0099, TryCatch #2 {all -> 0x0099, blocks: (B:9:0x0029, B:170:0x0418, B:172:0x041c, B:189:0x043f, B:183:0x042e, B:184:0x0435, B:191:0x0449, B:192:0x045b, B:21:0x006e, B:76:0x01a6, B:77:0x01a8, B:79:0x01b0, B:81:0x01b4, B:83:0x01b8, B:86:0x01be, B:93:0x01cc, B:95:0x01eb, B:99:0x0206, B:102:0x020b, B:103:0x021e, B:105:0x0225, B:106:0x023b, B:109:0x0245, B:94:0x01e9, B:193:0x045c, B:195:0x0464, B:198:0x046f, B:26:0x0081, B:65:0x0177, B:68:0x0180, B:73:0x0189, B:29:0x0091, B:59:0x0158, B:61:0x0160, B:63:0x0169, B:34:0x00a9, B:35:0x00f5, B:37:0x00fb, B:39:0x0105, B:42:0x010b, B:43:0x010f, B:45:0x0119, B:48:0x0123, B:50:0x0129, B:52:0x012d, B:55:0x0134, B:57:0x0148), top: B:208:0x000d, inners: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01e9 A[Catch: all -> 0x0099, TryCatch #2 {all -> 0x0099, blocks: (B:9:0x0029, B:170:0x0418, B:172:0x041c, B:189:0x043f, B:183:0x042e, B:184:0x0435, B:191:0x0449, B:192:0x045b, B:21:0x006e, B:76:0x01a6, B:77:0x01a8, B:79:0x01b0, B:81:0x01b4, B:83:0x01b8, B:86:0x01be, B:93:0x01cc, B:95:0x01eb, B:99:0x0206, B:102:0x020b, B:103:0x021e, B:105:0x0225, B:106:0x023b, B:109:0x0245, B:94:0x01e9, B:193:0x045c, B:195:0x0464, B:198:0x046f, B:26:0x0081, B:65:0x0177, B:68:0x0180, B:73:0x0189, B:29:0x0091, B:59:0x0158, B:61:0x0160, B:63:0x0169, B:34:0x00a9, B:35:0x00f5, B:37:0x00fb, B:39:0x0105, B:42:0x010b, B:43:0x010f, B:45:0x0119, B:48:0x0123, B:50:0x0129, B:52:0x012d, B:55:0x0134, B:57:0x0148), top: B:208:0x000d, inners: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0205  */
    /* JADX WARN: Type inference failed for: r11v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v15, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r15v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v60, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v63, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v64, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v67, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v28, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v30, types: [java.lang.Object] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        wza wzaVar;
        Throwable th;
        Closeable closeableH;
        int i;
        ArrayList arrayList;
        String str;
        Object objValueOf;
        Object objA;
        String str2;
        ArrayList arrayList2;
        Object objB;
        ArrayList arrayList3;
        ArrayList arrayList4;
        vwv vwvVar;
        boolean z;
        vwv vwvVar2;
        ekgb ekgbVarA;
        ajna ajnaVarB;
        Object objD;
        ekgb ekgbVar;
        String str3;
        ajlu ajluVar;
        amie amieVar;
        int i2;
        Closeable closeable;
        Object obj2;
        List list;
        Iterator it;
        Object objC;
        int i3;
        ekgb ekgbVar2;
        List list2;
        amie amieVar2;
        ArrayList arrayList5;
        fcyl fcylVar = fcyl.a;
        int i4 = this.a;
        try {
            try {
                try {
                    if (i4 == 0) {
                        fctl.b(obj);
                        closeableH = eiiy.h("MapiMessageSender#prepareForSending");
                        ekrw ekrwVarH = wyy.a.h();
                        ekrwVarH.X(eksq.a, "BugleComposeRow2");
                        ekrd ekrdVar = (ekrd) ekrwVarH.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/send/MapiMessageSender$prepareForSending$$inlined$withLegacyPropagatingContext$1", "invokeSuspend", 121, "MapiMessageSender.kt");
                        vvw vvwVar = this.b;
                        vwv vwvVar3 = this.c;
                        ajna ajnaVarB2 = vwvVar3.b();
                        ajna ajnaVarA = vwvVar3.a();
                        Long l = new Long(vwvVar3.e());
                        wyy wyyVar = this.d;
                        ekrdVar.K("Preparing to send %s with minimum: %s, bestAvailable: %s, maxMessageSizeBytes %d, mediaCapabilities: %s", vvwVar, ajnaVarB2, ajnaVarA, l, wyyVar.g);
                        List<vvs> list3 = vvwVar.b;
                        arrayList = new ArrayList();
                        for (vvs vvsVar : list3) {
                            vvr vvrVar = vvsVar instanceof vvr ? (vvr) vvsVar : null;
                            if (vvrVar != null) {
                                arrayList.add(vvrVar);
                            }
                        }
                        if (arrayList.size() != list3.size()) {
                            wza wzaVar2 = new wza(6);
                            fczl.a(closeableH, null);
                            return wzaVar2;
                        }
                        if (arrayList.size() == 1 && (str = vvwVar.a) != null && !fdgn.H(str)) {
                            if (((Boolean) ((cczi) crbf.aZ.get()).e()).booleanValue()) {
                                this.p = closeableH;
                                this.h = arrayList;
                                this.a = 1;
                                objValueOf = Boolean.valueOf(wyyVar.e instanceof PenpalBotConversationId);
                            } else {
                                ArrayList arrayList6 = arrayList;
                                arrayList2 = arrayList6;
                                if (this.c.q()) {
                                    wyy wyyVar2 = this.d;
                                    this.p = closeableH;
                                    this.h = arrayList6;
                                    this.a = 2;
                                    objA = wyyVar2.a(this);
                                    arrayList3 = arrayList6;
                                }
                                arrayList = arrayList2;
                            }
                            return fcylVar;
                        }
                        str2 = null;
                        ArrayList arrayList7 = arrayList;
                        wyy wyyVar3 = this.d;
                        Long l2 = new Long(this.c.e());
                        this.p = closeableH;
                        this.h = str2;
                        this.i = arrayList7;
                        this.a = 3;
                        objB = wyyVar3.b(arrayList7, str2, l2, this);
                        arrayList4 = arrayList7;
                        if (objB != fcylVar) {
                        }
                        return fcylVar;
                    }
                    if (i4 == 1) {
                        ?? r2 = (List) this.h;
                        closeableH = (Closeable) this.p;
                        fctl.b(obj);
                        arrayList = r2;
                        objValueOf = obj;
                    } else {
                        if (i4 == 2) {
                            ?? r22 = (List) this.h;
                            closeableH = (Closeable) this.p;
                            fctl.b(obj);
                            objA = obj;
                            arrayList3 = r22;
                            arrayList2 = arrayList3;
                            if (((Boolean) objA).booleanValue()) {
                                arrayList = arrayList3;
                                str2 = this.b.a;
                                ArrayList arrayList72 = arrayList;
                                wyy wyyVar32 = this.d;
                                Long l22 = new Long(this.c.e());
                                this.p = closeableH;
                                this.h = str2;
                                this.i = arrayList72;
                                this.a = 3;
                                objB = wyyVar32.b(arrayList72, str2, l22, this);
                                arrayList4 = arrayList72;
                                if (objB != fcylVar) {
                                    List list4 = (List) objB;
                                    wno wnoVar = (wno) fcva.Y(list4);
                                    if (wnoVar == null) {
                                    }
                                    if (!(wnqVar instanceof amwm)) {
                                    }
                                    if ((amwmVar == null ? amwmVar.l() : null) == null) {
                                    }
                                    if (i == 0) {
                                    }
                                    wyy wyyVar4 = this.d;
                                    amif amifVar = wyyVar4.j;
                                    amie amieVarA = amifVar.a();
                                    String str4 = vvwVarC.a;
                                    vwvVar = this.c;
                                    z = vwvVar.b().g;
                                    int size = arrayList4.size() + (str4 == null ? 1 : 0);
                                    if (z) {
                                    }
                                    vwvVar2 = vwvVar;
                                    ekgbVarA = null;
                                    ajlu ajluVar2 = wyyVar4.c;
                                    ajnaVarB = vwvVar2.b();
                                    this.p = closeableH;
                                    this.h = str2;
                                    this.i = list4;
                                    this.j = vvwVarC;
                                    this.k = amieVarA;
                                    this.l = ekgbVarA;
                                    this.m = ajnaVarB;
                                    this.n = ajluVar2;
                                    this.o = i;
                                    this.a = 4;
                                    objD = wyyVar4.d(vvwVarC, this);
                                    if (objD != fcylVar) {
                                    }
                                }
                                return fcylVar;
                            }
                            arrayList = arrayList2;
                            str2 = null;
                            ArrayList arrayList722 = arrayList;
                            wyy wyyVar322 = this.d;
                            Long l222 = new Long(this.c.e());
                            this.p = closeableH;
                            this.h = str2;
                            this.i = arrayList722;
                            this.a = 3;
                            objB = wyyVar322.b(arrayList722, str2, l222, this);
                            arrayList4 = arrayList722;
                            if (objB != fcylVar) {
                            }
                            return fcylVar;
                        }
                        if (i4 == 3) {
                            ?? r23 = this.i;
                            str2 = (String) this.h;
                            closeableH = (Closeable) this.p;
                            fctl.b(obj);
                            objB = obj;
                            arrayList4 = r23;
                            List list42 = (List) objB;
                            wno wnoVar2 = (wno) fcva.Y(list42);
                            wnq wnqVar = wnoVar2 == null ? wnoVar2.a : null;
                            amwm amwmVar = !(wnqVar instanceof amwm) ? (amwm) wnqVar : null;
                            int i5 = (amwmVar == null ? amwmVar.l() : null) == null ? 1 : 0;
                            vvw vvwVarC = i5 == 0 ? vvw.c(this.b, null, null, null, false, null, null, false, 0, null, 2046) : this.b;
                            wyy wyyVar42 = this.d;
                            amif amifVar2 = wyyVar42.j;
                            amie amieVarA2 = amifVar2.a();
                            String str42 = vvwVarC.a;
                            vwvVar = this.c;
                            z = vwvVar.b().g;
                            int size2 = arrayList4.size() + (str42 == null ? 1 : 0);
                            if (z || size2 <= 1) {
                                vwvVar2 = vwvVar;
                                ekgbVarA = null;
                            } else {
                                fddq fddqVarR = fddu.r(0, size2);
                                ArrayList arrayList8 = new ArrayList(fcva.p(fddqVarR, 10));
                                fcvy it2 = fddqVarR.iterator();
                                while (((fddp) it2).a) {
                                    it2.a();
                                    arrayList8.add(Long.valueOf(amifVar2.a().a));
                                    vwvVar = vwvVar;
                                }
                                vwvVar2 = vwvVar;
                                ekgbVarA = ekfv.a(arrayList8);
                            }
                            ajlu ajluVar22 = wyyVar42.c;
                            ajnaVarB = vwvVar2.b();
                            this.p = closeableH;
                            this.h = str2;
                            this.i = list42;
                            this.j = vvwVarC;
                            this.k = amieVarA2;
                            this.l = ekgbVarA;
                            this.m = ajnaVarB;
                            this.n = ajluVar22;
                            this.o = i5;
                            this.a = 4;
                            objD = wyyVar42.d(vvwVarC, this);
                            if (objD != fcylVar) {
                                ekgbVar = ekgbVarA;
                                str3 = str2;
                                ajluVar = ajluVar22;
                                amieVar = amieVarA2;
                                i2 = i5;
                                closeable = closeableH;
                                obj2 = vvwVarC;
                                list = list42;
                                amwf amwfVar = (amwf) objD;
                                ArrayList arrayList9 = new ArrayList(fcva.p(list, 10));
                                it = list.iterator();
                                while (it.hasNext()) {
                                }
                                ekgb ekgbVarA2 = ekfv.a(arrayList9);
                                MessageId messageId = ((vvw) obj2).e;
                                EditingData editingData = ((vvw) obj2).f;
                                eiju eijuVarK = ajluVar.k(ajnaVarB, amwfVar, ekgbVarA2, messageId, editingData == null ? editingData.a : null, amieVar, this.e.f, this.f, ekgbVar);
                                ekgb ekgbVar3 = ekgbVar;
                                eijuVarK.getClass();
                                this.p = closeable;
                                this.h = str3;
                                this.i = list;
                                this.j = obj2;
                                this.k = amieVar;
                                this.l = ekgbVar3;
                                this.m = null;
                                this.n = null;
                                this.o = i2;
                                this.a = 5;
                                objC = fdxs.c(eijuVarK, this);
                                if (objC != fcylVar) {
                                }
                            }
                            return fcylVar;
                        }
                        if (i4 != 4) {
                            i3 = this.o;
                            ?? r24 = this.l;
                            ?? r3 = this.k;
                            Object obj3 = this.j;
                            ?? r12 = this.i;
                            str3 = (String) this.h;
                            Closeable closeable2 = (Closeable) this.p;
                            fctl.b(obj);
                            objC = obj;
                            closeable = closeable2;
                            obj2 = obj3;
                            ekgbVar2 = r24;
                            amieVar2 = r3;
                            list2 = r12;
                            ajlx ajlxVar = (ajlx) objC;
                            vto vtoVar = this.g;
                            if (str3 != null || i3 == 0) {
                                str3 = null;
                            }
                            List<vvs> list5 = ((vvw) obj2).b;
                            arrayList5 = new ArrayList();
                            for (vvs vvsVar2 : list5) {
                                vvr vvrVar2 = vvsVar2 instanceof vvr ? (vvr) vvsVar2 : null;
                                if (vvrVar2 != null) {
                                    arrayList5.add(vvrVar2);
                                }
                            }
                            if (arrayList5.size() == list2.size()) {
                                throw new IllegalArgumentException("Draft has " + arrayList5.size() + " processed attachments but sending " + list2.size() + " attachments");
                            }
                            Iterable<fcvv> iterableL = fcva.L(arrayList5);
                            ArrayList<fcvv> arrayList10 = new ArrayList();
                            for (fcvv fcvvVar : iterableL) {
                                int i6 = fcvvVar.a;
                                dltd dltdVar = ((vvr) fcvvVar.b).a;
                                dohr dohrVar = dltdVar instanceof dohr ? (dohr) dltdVar : null;
                                fcvv fcvvVar2 = dohrVar != null ? new fcvv(i6, dohrVar) : null;
                                if (fcvvVar2 != null) {
                                    arrayList10.add(fcvvVar2);
                                }
                            }
                            LinkedHashMap linkedHashMap = new LinkedHashMap(fddu.f(fcwa.a(fcva.p(arrayList10, 10)), 16));
                            for (fcvv fcvvVar3 : arrayList10) {
                                int i7 = fcvvVar3.a;
                                dohr dohrVar2 = (dohr) fcvvVar3.b;
                                Uri uri = ((wno) list2.get(i7)).b;
                                if (uri == null) {
                                    throw new IllegalArgumentException(dohrVar2.fq().concat(" has null DraftAttachmentContent.originalUri"));
                                }
                                fcti fctiVar = new fcti(dohrVar2, uri);
                                linkedHashMap.put(fctiVar.a, fctiVar.b);
                            }
                            fcxe fcxeVar = new fcxe();
                            if (arrayList5.size() == 1 && str3 != null) {
                                fcxeVar.put(((vvr) fcva.N(arrayList5)).a, str3);
                            }
                            wyi wyiVar = new wyi(amieVar2, new vvg((vvw) obj2, vtoVar, linkedHashMap, fcwa.b(fcxeVar)), ekgbVar2);
                            ajlxVar.getClass();
                            wyj wyjVar = new wyj(ajlxVar, ((vvw) obj2).g, wyiVar);
                            fczl.a(closeable, null);
                            return wyjVar;
                        }
                        i2 = this.o;
                        ?? r32 = this.n;
                        ?? r11 = this.m;
                        ?? r122 = this.l;
                        ?? r13 = this.k;
                        obj2 = this.j;
                        ?? r15 = this.i;
                        String str5 = (String) this.h;
                        closeable = (Closeable) this.p;
                        try {
                            try {
                                fctl.b(obj);
                                objD = obj;
                                ajluVar = r32;
                                ajnaVarB = r11;
                                ekgbVar = r122;
                                amieVar = r13;
                                list = r15;
                                str3 = str5;
                                amwf amwfVar2 = (amwf) objD;
                                ArrayList arrayList92 = new ArrayList(fcva.p(list, 10));
                                it = list.iterator();
                                while (it.hasNext()) {
                                    arrayList92.add(((wno) it.next()).a);
                                }
                                ekgb ekgbVarA22 = ekfv.a(arrayList92);
                                MessageId messageId2 = ((vvw) obj2).e;
                                EditingData editingData2 = ((vvw) obj2).f;
                                eiju eijuVarK2 = ajluVar.k(ajnaVarB, amwfVar2, ekgbVarA22, messageId2, editingData2 == null ? editingData2.a : null, amieVar, this.e.f, this.f, ekgbVar);
                                ekgb ekgbVar32 = ekgbVar;
                                eijuVarK2.getClass();
                                this.p = closeable;
                                this.h = str3;
                                this.i = list;
                                this.j = obj2;
                                this.k = amieVar;
                                this.l = ekgbVar32;
                                this.m = null;
                                this.n = null;
                                this.o = i2;
                                this.a = 5;
                                objC = fdxs.c(eijuVarK2, this);
                                if (objC != fcylVar) {
                                    return fcylVar;
                                }
                                i3 = i2;
                                ekgbVar2 = ekgbVar32;
                                amieVar2 = amieVar;
                                list2 = list;
                                ajlx ajlxVar2 = (ajlx) objC;
                                vto vtoVar2 = this.g;
                                if (str3 != null) {
                                    str3 = null;
                                }
                                List<vvs> list52 = ((vvw) obj2).b;
                                arrayList5 = new ArrayList();
                                while (r0.hasNext()) {
                                }
                                if (arrayList5.size() == list2.size()) {
                                }
                            } catch (ajlf e) {
                                e = e;
                                Closeable closeable3 = closeable;
                                int i8 = e.a;
                                if (i8 == 0) {
                                    e.toString();
                                    throw new IllegalStateException("ComposeConstraintViolationException  has null reason: ".concat(e.toString()));
                                }
                                int i9 = i8 - 1;
                                if (i9 == 0) {
                                    i = 1;
                                } else if (i9 == 1) {
                                    i = 2;
                                } else if (i9 == 2) {
                                    i = 3;
                                } else if (i9 == 4) {
                                    i = 4;
                                } else {
                                    if (i9 != 5) {
                                        throw new IllegalStateException("Compose Row does not use PendingAttachments, but MAPI says we did", e);
                                    }
                                    i = 5;
                                }
                                wzaVar = new wza(i, e);
                                fczl.a(closeable3, null);
                                return wzaVar;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            closeableH = closeable;
                            try {
                                throw th;
                            } catch (Throwable th3) {
                                fczl.a(closeableH, th);
                                throw th3;
                            }
                        }
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
            } catch (ajlf e2) {
                e = e2;
            }
        } catch (wmt e3) {
            if (!(e3.getCause() instanceof xai)) {
                throw e3;
            }
            wzaVar = new wza(7);
            fczl.a(closeableH, null);
            return wzaVar;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        wyt wytVar = new wyt(fcxyVar, this.b, this.c, this.d, this.e, this.f, this.g);
        wytVar.p = obj;
        return wytVar;
    }
}
