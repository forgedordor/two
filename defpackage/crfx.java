package defpackage;

import android.database.Cursor;
import android.net.Uri;
import android.provider.ContactsContract;
import android.text.TextUtils;
import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.MessageIdType;
import com.google.android.apps.messaging.shared.util.p2p.ClassificationResult;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class crfx extends fcyz implements fdat {
    final /* synthetic */ crgd a;
    final /* synthetic */ ezda b;
    final /* synthetic */ boolean c;
    final /* synthetic */ ejlu d;
    final /* synthetic */ MessageCoreData e;
    final /* synthetic */ crap f;
    private /* synthetic */ Object g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public crfx(fcxy fcxyVar, crgd crgdVar, ezda ezdaVar, boolean z, ejlu ejluVar, MessageCoreData messageCoreData, crap crapVar) {
        super(2, fcxyVar);
        this.a = crgdVar;
        this.b = ezdaVar;
        this.c = z;
        this.d = ejluVar;
        this.e = messageCoreData;
        this.f = crapVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((crfx) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0376  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x053e  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0549  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x05af  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x05cf  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x06f9 A[PHI: r22 r24 r25 r26 r27
      0x06f9: PHI (r22v3 java.util.Iterator) = 
      (r22v0 java.util.Iterator)
      (r22v0 java.util.Iterator)
      (r22v0 java.util.Iterator)
      (r22v0 java.util.Iterator)
      (r22v0 java.util.Iterator)
      (r22v0 java.util.Iterator)
      (r22v0 java.util.Iterator)
      (r22v0 java.util.Iterator)
      (r22v0 java.util.Iterator)
      (r22v0 java.util.Iterator)
      (r22v0 java.util.Iterator)
      (r22v0 java.util.Iterator)
      (r22v0 java.util.Iterator)
      (r22v0 java.util.Iterator)
      (r22v0 java.util.Iterator)
      (r22v0 java.util.Iterator)
      (r22v0 java.util.Iterator)
      (r22v0 java.util.Iterator)
      (r22v0 java.util.Iterator)
      (r22v0 java.util.Iterator)
      (r22v1 java.util.Iterator)
      (r22v4 java.util.Iterator)
     binds: [B:260:0x0697, B:262:0x069d, B:279:0x06e0, B:273:0x06bb, B:258:0x067a, B:253:0x065d, B:250:0x064e, B:247:0x063d, B:242:0x060b, B:233:0x05af, B:230:0x05a4, B:218:0x055c, B:215:0x054d, B:212:0x053e, B:208:0x04ef, B:197:0x047f, B:172:0x03ee, B:173:0x03f0, B:168:0x03d8, B:156:0x039f, B:149:0x0374, B:39:0x015f] A[DONT_GENERATE, DONT_INLINE]
      0x06f9: PHI (r24v14 int) = 
      (r24v0 int)
      (r24v0 int)
      (r24v0 int)
      (r24v0 int)
      (r24v0 int)
      (r24v0 int)
      (r24v0 int)
      (r24v0 int)
      (r24v0 int)
      (r24v0 int)
      (r24v0 int)
      (r24v0 int)
      (r24v0 int)
      (r24v0 int)
      (r24v0 int)
      (r24v0 int)
      (r24v0 int)
      (r24v0 int)
      (r24v0 int)
      (r24v0 int)
      (r24v3 int)
      (r24v15 int)
     binds: [B:260:0x0697, B:262:0x069d, B:279:0x06e0, B:273:0x06bb, B:258:0x067a, B:253:0x065d, B:250:0x064e, B:247:0x063d, B:242:0x060b, B:233:0x05af, B:230:0x05a4, B:218:0x055c, B:215:0x054d, B:212:0x053e, B:208:0x04ef, B:197:0x047f, B:172:0x03ee, B:173:0x03f0, B:168:0x03d8, B:156:0x039f, B:149:0x0374, B:39:0x015f] A[DONT_GENERATE, DONT_INLINE]
      0x06f9: PHI (r25v20 crap) = 
      (r25v1 crap)
      (r25v1 crap)
      (r25v1 crap)
      (r25v1 crap)
      (r25v1 crap)
      (r25v1 crap)
      (r25v1 crap)
      (r25v1 crap)
      (r25v1 crap)
      (r25v1 crap)
      (r25v1 crap)
      (r25v1 crap)
      (r25v1 crap)
      (r25v1 crap)
      (r25v1 crap)
      (r25v1 crap)
      (r25v1 crap)
      (r25v1 crap)
      (r25v1 crap)
      (r25v1 crap)
      (r25v5 crap)
      (r25v21 crap)
     binds: [B:260:0x0697, B:262:0x069d, B:279:0x06e0, B:273:0x06bb, B:258:0x067a, B:253:0x065d, B:250:0x064e, B:247:0x063d, B:242:0x060b, B:233:0x05af, B:230:0x05a4, B:218:0x055c, B:215:0x054d, B:212:0x053e, B:208:0x04ef, B:197:0x047f, B:172:0x03ee, B:173:0x03f0, B:168:0x03d8, B:156:0x039f, B:149:0x0374, B:39:0x015f] A[DONT_GENERATE, DONT_INLINE]
      0x06f9: PHI (r26v19 java.util.ArrayList) = 
      (r26v1 java.util.ArrayList)
      (r26v1 java.util.ArrayList)
      (r26v1 java.util.ArrayList)
      (r26v1 java.util.ArrayList)
      (r26v1 java.util.ArrayList)
      (r26v1 java.util.ArrayList)
      (r26v1 java.util.ArrayList)
      (r26v1 java.util.ArrayList)
      (r26v1 java.util.ArrayList)
      (r26v1 java.util.ArrayList)
      (r26v1 java.util.ArrayList)
      (r26v1 java.util.ArrayList)
      (r26v1 java.util.ArrayList)
      (r26v1 java.util.ArrayList)
      (r26v1 java.util.ArrayList)
      (r26v1 java.util.ArrayList)
      (r26v1 java.util.ArrayList)
      (r26v1 java.util.ArrayList)
      (r26v1 java.util.ArrayList)
      (r26v1 java.util.ArrayList)
      (r26v5 java.util.ArrayList)
      (r26v20 java.util.ArrayList)
     binds: [B:260:0x0697, B:262:0x069d, B:279:0x06e0, B:273:0x06bb, B:258:0x067a, B:253:0x065d, B:250:0x064e, B:247:0x063d, B:242:0x060b, B:233:0x05af, B:230:0x05a4, B:218:0x055c, B:215:0x054d, B:212:0x053e, B:208:0x04ef, B:197:0x047f, B:172:0x03ee, B:173:0x03f0, B:168:0x03d8, B:156:0x039f, B:149:0x0374, B:39:0x015f] A[DONT_GENERATE, DONT_INLINE]
      0x06f9: PHI (r27v17 int) = 
      (r27v1 int)
      (r27v1 int)
      (r27v1 int)
      (r27v1 int)
      (r27v1 int)
      (r27v1 int)
      (r27v1 int)
      (r27v1 int)
      (r27v1 int)
      (r27v1 int)
      (r27v1 int)
      (r27v1 int)
      (r27v1 int)
      (r27v1 int)
      (r27v1 int)
      (r27v1 int)
      (r27v1 int)
      (r27v1 int)
      (r27v1 int)
      (r27v1 int)
      (r27v5 int)
      (r27v18 int)
     binds: [B:260:0x0697, B:262:0x069d, B:279:0x06e0, B:273:0x06bb, B:258:0x067a, B:253:0x065d, B:250:0x064e, B:247:0x063d, B:242:0x060b, B:233:0x05af, B:230:0x05a4, B:218:0x055c, B:215:0x054d, B:212:0x053e, B:208:0x04ef, B:197:0x047f, B:172:0x03ee, B:173:0x03f0, B:168:0x03d8, B:156:0x039f, B:149:0x0374, B:39:0x015f] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Iterator it;
        crap crapVar;
        ArrayList arrayList;
        int i;
        int i2;
        boolean z;
        int i3;
        ezgi ezgiVar;
        cqiz cqizVar;
        Cursor cursorA;
        Throwable th;
        Uri uri;
        fctl.b(obj);
        crgu crguVar = (crgu) this.a.m.b();
        ezda ezdaVar = this.b;
        ezdaVar.getClass();
        ejlu ejluVar = this.d;
        ejluVar.getClass();
        MessageCoreData messageCoreData = this.e;
        messageCoreData.getClass();
        crap crapVar2 = this.f;
        crapVar2.getClass();
        cqbd cqbdVarC = crguVar.g.c();
        cqbdVarC.y("suggestionsCount of GetSuggestionsResponse", ezdaVar.b.size());
        cqbdVarC.r();
        ezac ezacVarB = ezac.b(ezdaVar.f);
        if (ezacVarB == null) {
            ezacVarB = ezac.UNRECOGNIZED;
        }
        ezacVarB.getClass();
        if (ezacVarB == ezac.UNRECOGNIZED) {
            ezacVarB = ezac.UNKNOWN_REJECTION_REASON;
        }
        crapVar2.b(ezacVarB);
        evtg evtgVar = ezdaVar.b;
        evtgVar.getClass();
        if (evtgVar.isEmpty()) {
            return crapVar2;
        }
        MessageIdType messageIdTypeC = messageCoreData.C();
        messageIdTypeC.getClass();
        ConversationIdType conversationIdTypeA = messageCoreData.A();
        conversationIdTypeA.getClass();
        evtg<ezgi> evtgVar2 = ezdaVar.b;
        evtgVar2.getClass();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList(fcva.p(evtgVar2, 10));
        for (ezgi ezgiVar2 : evtgVar2) {
            ezgg ezggVar = ezgiVar2.e;
            if (ezggVar == null) {
                ezggVar = ezgg.b;
            }
            ezgf ezgfVar = (ezgf) ezggVar.toBuilder();
            String strB = messageIdTypeC.b();
            ezgfVar.copyOnWrite();
            ezgg ezggVar2 = (ezgg) ezgfVar.instance;
            strB.getClass();
            ezggVar2.m = strB;
            String strA = conversationIdTypeA.a();
            ezgfVar.copyOnWrite();
            ezgg ezggVar3 = (ezgg) ezgfVar.instance;
            strA.getClass();
            ezggVar3.n = strA;
            ezgh ezghVar = (ezgh) ezgiVar2.toBuilder();
            ezghVar.copyOnWrite();
            ezgi ezgiVar3 = (ezgi) ezghVar.instance;
            ezgg ezggVar4 = (ezgg) ezgfVar.build();
            ezggVar4.getClass();
            ezgiVar3.e = ezggVar4;
            ezgiVar3.b |= 1;
            evsn evsnVarBuild = ezghVar.build();
            evsnVarBuild.getClass();
            arrayList6.add((ezgi) evsnVarBuild);
        }
        int i4 = 1;
        Iterator it2 = arrayList6.iterator();
        int i5 = -1;
        int i6 = 0;
        int i7 = 0;
        while (it2.hasNext()) {
            Object next = it2.next();
            int i8 = i6 + 1;
            if (i6 < 0) {
                fcva.m();
            }
            ezgi ezgiVarA = (ezgi) next;
            int i9 = ezgiVarA.c;
            if (i9 == 2) {
                if (((Boolean) crgu.a.e()).booleanValue()) {
                    if (((cqmb) crguVar.d.b()).g((ezgiVarA.c == 2 ? (ezgk) ezgiVarA.d : ezgk.a).c)) {
                        ezgiVarA = crguVar.a(ezgiVarA, ezan.EMOJI);
                    }
                }
                arrayList2.add(ezgiVarA);
            } else if (i9 == 15) {
                arrayList2.add(crguVar.a(ezgiVarA, ezan.SCRIPTED_REPLY));
            } else if (i9 == 3) {
                arrayList2.add(crguVar.a(ezgiVarA, ezan.LOCATION));
            } else if (i9 == 5) {
                arrayList2.add(crguVar.a(ezgiVarA, ezan.GIF));
            } else if (i9 == 7) {
                arrayList2.add(crguVar.a(ezgiVarA, ezan.ASSISTANT_QUERY));
            } else {
                if (i9 == 6) {
                    int i10 = ((ezbs) ezgiVarA.d).d;
                    int i11 = i10 != 0 ? i10 != i4 ? i10 != 2 ? i10 != 3 ? 0 : 5 : 4 : 3 : 2;
                    if (i11 == 0) {
                        i11 = 1;
                    }
                    if (i11 - 2 == 1 && i7 < ((Number) crbf.H.e()).intValue() - 1) {
                        fcsu fcsuVar = crguVar.c;
                        fcsu fcsuVar2 = crguVar.b;
                        it = it2;
                        crgs crgsVar = new crgs(crguVar);
                        ezgiVarA.getClass();
                        ezbs ezbsVar = ezgiVarA.c == 6 ? (ezbs) ezgiVarA.d : ezbs.a;
                        ezbsVar.getClass();
                        if ((ezbsVar.b & 1) != 0) {
                            ezbq ezbqVar = ezbsVar.c;
                            if (ezbqVar == null) {
                                ezbqVar = ezbq.a;
                            }
                            ezbqVar.getClass();
                            if (!ezbqVar.b) {
                                evsf builder = ezgiVarA.toBuilder();
                                builder.getClass();
                                ezgh ezghVar2 = (ezgh) builder;
                                String str = ezbqVar.c;
                                str.getClass();
                                try {
                                    cqizVar = (cqiz) fcsuVar.b();
                                    i3 = i6;
                                } catch (Exception e) {
                                    e = e;
                                    crapVar = crapVar2;
                                    arrayList = arrayList6;
                                    i = i5;
                                    i3 = i6;
                                }
                                try {
                                    cursorA = (!((crma) cqizVar.d.b()).h() ? new bacf(cqizVar.c, Uri.EMPTY, null, null, null, null) : new bacf(cqizVar.c, ContactsContract.Contacts.CONTENT_URI.buildUpon().appendPath(str).build(), cqis.a, null, null, null)).a();
                                } catch (Exception e2) {
                                    e = e2;
                                    crapVar = crapVar2;
                                    arrayList = arrayList6;
                                    i = i5;
                                    i2 = i7;
                                    cqbd cqbdVarB = crguVar.g.b();
                                    cqbdVarB.I("Failed to query contact details for suggestion");
                                    cqbdVarB.s(e);
                                    ezgiVar = null;
                                    if (ezgiVar != null) {
                                    }
                                    i6 = i8;
                                    it2 = it;
                                    crapVar2 = crapVar;
                                    arrayList6 = arrayList;
                                    i4 = 1;
                                }
                                if (cursorA != null) {
                                    try {
                                        if (cursorA.moveToFirst()) {
                                            String string = cursorA.getString(0);
                                            String string2 = cursorA.getString(2);
                                            if (TextUtils.isEmpty(string) || TextUtils.isEmpty(string2)) {
                                                crapVar = crapVar2;
                                                arrayList = arrayList6;
                                                i = i5;
                                                i2 = i7;
                                                fczl.a(cursorA, null);
                                                ezgiVar = null;
                                                if (ezgiVar != null) {
                                                }
                                            } else {
                                                i2 = i7;
                                                try {
                                                    String string3 = cursorA.getString(1);
                                                    if (TextUtils.isEmpty(string3)) {
                                                        uri = null;
                                                    } else {
                                                        string3.getClass();
                                                        uri = Uri.parse(string3);
                                                    }
                                                    crapVar = crapVar2;
                                                    try {
                                                        arrayList = arrayList6;
                                                        try {
                                                            i = i5;
                                                            try {
                                                                Uri uriE = ((cpbn) fcsuVar2.b()).e(uri, string, ((alrj) crguVar.e.b()).f(), null);
                                                                ezgi ezgiVar4 = (ezgi) ezghVar2.instance;
                                                                evsf builder2 = (ezgiVar4.c == 6 ? (ezbs) ezgiVar4.d : ezbs.a).toBuilder();
                                                                builder2.getClass();
                                                                ezbr ezbrVar = (ezbr) builder2;
                                                                ezbrVar.copyOnWrite();
                                                                ezbs ezbsVar2 = (ezbs) ezbrVar.instance;
                                                                string.getClass();
                                                                ezbsVar2.f = string;
                                                                String string4 = uriE.toString();
                                                                ezbrVar.copyOnWrite();
                                                                ezbs ezbsVar3 = (ezbs) ezbrVar.instance;
                                                                string4.getClass();
                                                                ezbsVar3.h = string4;
                                                                ezbrVar.copyOnWrite();
                                                                ezbs ezbsVar4 = (ezbs) ezbrVar.instance;
                                                                string2.getClass();
                                                                ezbsVar4.g = string2;
                                                                ezghVar2.copyOnWrite();
                                                                ezgi ezgiVar5 = (ezgi) ezghVar2.instance;
                                                                ezbs ezbsVar5 = (ezbs) ezbrVar.build();
                                                                ezbsVar5.getClass();
                                                                ezgiVar5.d = ezbsVar5;
                                                                ezgiVar5.c = 6;
                                                                try {
                                                                    fczl.a(cursorA, null);
                                                                    ezgiVar = (ezgi) ezghVar2.build();
                                                                } catch (Exception e3) {
                                                                    e = e3;
                                                                    cqbd cqbdVarB2 = crguVar.g.b();
                                                                    cqbdVarB2.I("Failed to query contact details for suggestion");
                                                                    cqbdVarB2.s(e);
                                                                    ezgiVar = null;
                                                                    if (ezgiVar != null) {
                                                                        i7 = i2;
                                                                        i5 = i;
                                                                    }
                                                                    i6 = i8;
                                                                    it2 = it;
                                                                    crapVar2 = crapVar;
                                                                    arrayList6 = arrayList;
                                                                    i4 = 1;
                                                                }
                                                                if (ezgiVar != null) {
                                                                }
                                                            } catch (Throwable th2) {
                                                                th = th2;
                                                                th = th;
                                                                try {
                                                                    throw th;
                                                                } catch (Throwable th3) {
                                                                    fczl.a(cursorA, th);
                                                                    throw th3;
                                                                }
                                                            }
                                                        } catch (Throwable th4) {
                                                            th = th4;
                                                            i = i5;
                                                            th = th;
                                                            throw th;
                                                        }
                                                    } catch (Throwable th5) {
                                                        th = th5;
                                                        arrayList = arrayList6;
                                                        i = i5;
                                                        th = th;
                                                        throw th;
                                                    }
                                                } catch (Throwable th6) {
                                                    th = th6;
                                                    crapVar = crapVar2;
                                                }
                                            }
                                        } else {
                                            crapVar = crapVar2;
                                            arrayList = arrayList6;
                                            i = i5;
                                            i2 = i7;
                                            fczl.a(cursorA, null);
                                            ezgiVar = null;
                                            if (ezgiVar != null) {
                                                arrayList2.add(crgsVar.a.a(ezgiVar, ezan.CONTACT));
                                                i7 = i2 + 1;
                                                i5 = i3;
                                            }
                                        }
                                    } catch (Throwable th7) {
                                        th = th7;
                                        crapVar = crapVar2;
                                        arrayList = arrayList6;
                                        i = i5;
                                        i2 = i7;
                                    }
                                } else {
                                    crapVar = crapVar2;
                                    arrayList = arrayList6;
                                    i = i5;
                                    i2 = i7;
                                    fczl.a(cursorA, null);
                                    ezgiVar = null;
                                    if (ezgiVar != null) {
                                    }
                                }
                            }
                        }
                        i6 = i8;
                        it2 = it;
                        crapVar2 = crapVar;
                        arrayList6 = arrayList;
                        i4 = 1;
                    }
                    crapVar = crapVar2;
                    arrayList = arrayList6;
                    i = i5;
                    i2 = i7;
                } else {
                    it = it2;
                    crapVar = crapVar2;
                    arrayList = arrayList6;
                    i = i5;
                    i2 = i7;
                    if (i9 == 9) {
                        cras crasVarD = ClassificationResult.d();
                        ezgg ezggVar5 = ezgiVarA.e;
                        if (ezggVar5 == null) {
                            ezggVar5 = ezgg.b;
                        }
                        crasVarD.c(ezggVar5.f);
                        ((cram) crasVarD).a = 1;
                        arrayList3.add(crasVarD.a());
                    } else if (i9 == 22) {
                        cras crasVarD2 = ClassificationResult.d();
                        ezgg ezggVar6 = ezgiVarA.e;
                        if (ezggVar6 == null) {
                            ezggVar6 = ezgg.b;
                        }
                        crasVarD2.c(ezggVar6.f);
                        ((cram) crasVarD2).a = 3;
                        ezgg ezggVar7 = ezgiVarA.e;
                        if (ezggVar7 == null) {
                            ezggVar7 = ezgg.b;
                        }
                        ezdi ezdiVar = ezggVar7.i;
                        if (ezdiVar == null) {
                            ezdiVar = ezdi.a;
                        }
                        crasVarD2.b(ezdiVar.b);
                        arrayList3.add(crasVarD2.a());
                    } else if (i9 != 12) {
                        if (i9 != 13) {
                            if (i9 != 20) {
                                arrayList2.add(crguVar.a(ezgiVarA, ezan.SILENT));
                            } else if (i9 == 14) {
                                arrayList2.add(crguVar.a(ezgiVarA, ezan.DUO_CALL));
                            } else if (i9 == 19) {
                                arrayList2.add(crguVar.a(ezgiVarA, ezan.CALENDAR));
                            } else if (i9 == 24) {
                                if (!((Boolean) creq.a.e()).booleanValue()) {
                                    if (((Boolean) ((cczi) tet.b.get()).e()).booleanValue()) {
                                        ezgg ezggVar8 = ezgiVarA.e;
                                        if (ezggVar8 == null) {
                                            ezggVar8 = ezgg.b;
                                        }
                                        if (new evsz(ezggVar8.h, ezgg.a).contains(ezar.SUGGESTION_TAG_BIRTHDAY)) {
                                        }
                                    }
                                    if (ezgiVarA.c != 23) {
                                    }
                                }
                                arrayList2.add(ezgiVarA);
                            } else if (ezgiVarA.c != 23) {
                                ezgc ezgcVar = (ezgc) ezgd.a.createBuilder();
                                ezah ezahVar = ezah.NUDGE_CLASSIFICATION;
                                ezgcVar.copyOnWrite();
                                ((ezgd) ezgcVar.instance).d = ezahVar.a();
                                arrayList4.add(ezgcVar.build());
                            } else if (((Boolean) ((cczi) tet.k.get()).e()).booleanValue() && ezgiVarA.c == 25) {
                                ezgc ezgcVar2 = (ezgc) ezgd.a.createBuilder();
                                ezah ezahVar2 = ezah.SAVE_BIRTHDAY_CLASSIFICATION;
                                ezgcVar2.copyOnWrite();
                                ((ezgd) ezgcVar2.instance).d = ezahVar2.a();
                                ezfl ezflVar = ezgiVarA.c == 25 ? (ezfl) ezgiVarA.d : ezfl.a;
                                ezgcVar2.copyOnWrite();
                                ezgd ezgdVar = (ezgd) ezgcVar2.instance;
                                ezflVar.getClass();
                                ezgdVar.c = ezflVar;
                                ezgdVar.b = 4;
                                arrayList5.add(ezgcVar2.build());
                            } else if (((Boolean) ((cczi) czzm.a.get()).e()).booleanValue() && ezgiVarA.c == 26) {
                                arrayList2.add(crguVar.a(ezgiVarA, ezan.STARRING));
                            } else {
                                int i12 = ezgiVarA.c;
                                if (i12 == 18) {
                                    arrayList2.add(crguVar.a(ezgiVarA, ezan.COPY_OTP));
                                } else if (i12 == 27) {
                                    arrayList2.add(crguVar.a(ezgiVarA, ezan.SCREEN_EFFECTS));
                                } else if (i12 == 28 && ((Boolean) crguVar.f.b()).booleanValue()) {
                                    arrayList2.add(crguVar.a(ezgiVarA, ezan.SELFIE_GIF));
                                } else if (((Boolean) ((cczi) crbf.bx.get()).e()).booleanValue() && ezgiVarA.c == 30) {
                                    ezgiVarA.getClass();
                                    int iB = ezdz.b(((ezea) ezgiVarA.d).b);
                                    if (iB == 0) {
                                        iB = 1;
                                    }
                                    int i13 = iB - 2;
                                    if (i13 == 2 || i13 == 3 || i13 == 4 || i13 == 5) {
                                        ezgc ezgcVar3 = (ezgc) ezgd.a.createBuilder();
                                        ezah ezahVar3 = ezah.MOBILE_BERT_CLASSIFICATION;
                                        ezgcVar3.copyOnWrite();
                                        ((ezgd) ezgcVar3.instance).d = ezahVar3.a();
                                        ezea ezeaVar = ezgiVarA.c == 30 ? (ezea) ezgiVarA.d : ezea.a;
                                        ezgcVar3.copyOnWrite();
                                        ezgd ezgdVar2 = (ezgd) ezgcVar3.instance;
                                        ezeaVar.getClass();
                                        ezgdVar2.c = ezeaVar;
                                        ezgdVar2.b = 5;
                                        evsn evsnVarBuild2 = ezgcVar3.build();
                                        evsnVarBuild2.getClass();
                                        arrayList4.add(evsnVarBuild2);
                                    }
                                }
                            }
                        } else if (this.c) {
                            crgt crgtVar = new crgt(crguVar);
                            ezgiVarA.getClass();
                            ezcr ezcrVar = (ezcr) ezgiVarA.d;
                            ezcrVar.getClass();
                            String str2 = ezcrVar.b;
                            str2.getClass();
                            ArrayList<ezgi> arrayList7 = new ArrayList();
                            for (Object obj2 : arrayList2) {
                                if (((ezgi) obj2).c == 13) {
                                    arrayList7.add(obj2);
                                }
                            }
                            ArrayList arrayList8 = new ArrayList(fcva.p(arrayList7, 10));
                            for (ezgi ezgiVar6 : arrayList7) {
                                arrayList8.add((ezgiVar6.c == 13 ? (ezcr) ezgiVar6.d : ezcr.a).c);
                            }
                            etyp etypVarB = ejluVar.b(str2, null, (String) crbf.B.e(), ekfv.a(arrayList8));
                            etyb etybVar = etypVarB.g;
                            if (etybVar == null) {
                                etybVar = etyb.a;
                            }
                            String str3 = etybVar.c;
                            str3.getClass();
                            if (TextUtils.isEmpty(str3)) {
                                cqbd cqbdVarE = crguVar.g.e();
                                cqbdVarE.I("No sticker found for emotion suggestion");
                                cqbdVarE.A("emotion", str2);
                                cqbdVarE.r();
                            } else {
                                if (((Boolean) abvz.b.e()).booleanValue()) {
                                    ezgg ezggVar9 = ezgiVarA.e;
                                    if (ezggVar9 == null) {
                                        ezggVar9 = ezgg.b;
                                    }
                                    evsf builder3 = ezggVar9.toBuilder();
                                    builder3.getClass();
                                    ezgf ezgfVar2 = (ezgf) builder3;
                                    ezgfVar2.copyOnWrite();
                                    ((ezgg) ezgfVar2.instance).o = str2;
                                    ezgh ezghVar3 = (ezgh) ezgiVarA.toBuilder();
                                    ezghVar3.copyOnWrite();
                                    ezgi ezgiVar7 = (ezgi) ezghVar3.instance;
                                    ezgg ezggVar10 = (ezgg) ezgfVar2.build();
                                    ezggVar10.getClass();
                                    ezgiVar7.e = ezggVar10;
                                    z = true;
                                    ezgiVar7.b |= 1;
                                    evsn evsnVarBuild3 = ezghVar3.build();
                                    evsnVarBuild3.getClass();
                                    ezgiVarA = (ezgi) evsnVarBuild3;
                                } else {
                                    z = true;
                                }
                                String str4 = etypVarB.h;
                                str4.getClass();
                                if (z != TextUtils.isEmpty(str4)) {
                                    str2 = str4;
                                }
                                ezgh ezghVar4 = (ezgh) ezgiVarA.toBuilder();
                                ezcq ezcqVar = (ezcq) ezcrVar.toBuilder();
                                ezcqVar.copyOnWrite();
                                ((ezcr) ezcqVar.instance).c = str3;
                                ezcqVar.copyOnWrite();
                                ((ezcr) ezcqVar.instance).d = str2;
                                ezghVar4.copyOnWrite();
                                ezgi ezgiVar8 = (ezgi) ezghVar4.instance;
                                ezcr ezcrVar2 = (ezcr) ezcqVar.build();
                                ezcrVar2.getClass();
                                ezgiVar8.d = ezcrVar2;
                                ezgiVar8.c = 13;
                                evsn evsnVarBuild4 = ezghVar4.build();
                                evsnVarBuild4.getClass();
                                arrayList2.add(crgtVar.a.a((ezgi) evsnVarBuild4, ezan.EMOTION));
                            }
                        } else {
                            i9 = 13;
                            if (i9 != 20) {
                            }
                        }
                        i6 = i8;
                        it2 = it;
                        crapVar2 = crapVar;
                        arrayList6 = arrayList;
                        i4 = 1;
                    } else if (czwc.a()) {
                        arrayList2.add(ezgiVarA);
                    }
                }
                i7 = i2;
                i5 = i;
                i6 = i8;
                it2 = it;
                crapVar2 = crapVar;
                arrayList6 = arrayList;
                i4 = 1;
            }
            it = it2;
            crapVar = crapVar2;
            arrayList = arrayList6;
            i = i5;
            i2 = i7;
            i7 = i2;
            i5 = i;
            i6 = i8;
            it2 = it;
            crapVar2 = crapVar;
            arrayList6 = arrayList;
            i4 = 1;
        }
        crap crapVar3 = crapVar2;
        ArrayList arrayList9 = arrayList6;
        int i14 = i5;
        if (i14 >= 0) {
            int i15 = i14 + 1;
            ezgg ezggVar11 = ((ezgi) arrayList9.get(i14)).e;
            if (ezggVar11 == null) {
                ezggVar11 = ezgg.b;
            }
            evsf builder4 = ezggVar11.toBuilder();
            builder4.getClass();
            ezgf ezgfVar3 = (ezgf) builder4;
            ezgh ezghVar5 = (ezgh) ezgi.a.createBuilder();
            ezgfVar3.copyOnWrite();
            ((ezgg) ezgfVar3.instance).k = "PickContact";
            ezghVar5.copyOnWrite();
            ezgi ezgiVar9 = (ezgi) ezghVar5.instance;
            ezgg ezggVar12 = (ezgg) ezgfVar3.build();
            ezggVar12.getClass();
            ezgiVar9.e = ezggVar12;
            ezgiVar9.b |= 1;
            ezbs ezbsVar6 = ezbs.a;
            ezghVar5.copyOnWrite();
            ezgi ezgiVar10 = (ezgi) ezghVar5.instance;
            ezbsVar6.getClass();
            ezgiVar10.d = ezbsVar6;
            ezgiVar10.c = 6;
            evsn evsnVarBuild5 = ezghVar5.build();
            evsnVarBuild5.getClass();
            arrayList2.add(i15, (ezgi) evsnVarBuild5);
        }
        crapVar3.a = ekfv.a(arrayList2);
        crapVar3.f = (byte) (crapVar3.f | 1);
        crapVar3.b = ekfv.a(arrayList3);
        crapVar3.f = (byte) (crapVar3.f | 2);
        crapVar3.c = ekfv.a(arrayList4);
        crapVar3.f = (byte) (crapVar3.f | 4);
        crapVar3.d = ekfv.a(arrayList5);
        crapVar3.f = (byte) (crapVar3.f | 8);
        return crapVar3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        crfx crfxVar = new crfx(fcxyVar, this.a, this.b, this.c, this.d, this.e, this.f);
        crfxVar.g = obj;
        return crfxVar;
    }
}
