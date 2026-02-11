package defpackage;

import com.google.android.libraries.abuse.hades.tartarus.runtime.Data;
import com.google.android.libraries.abuse.hades.tartarus.runtime.TartarusKt;
import j$.util.Optional;
import java.io.Closeable;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dhvx implements dhwc {
    private static final ekrg a = ekrg.c("com/google/android/libraries/abuse/hades/moirai/protections/DefaultProtectionsExtractor");
    private final dhnz b;
    private final dhub c;
    private final Optional d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dhvx(dhnz dhnzVar, dhub dhubVar, Optional optional) {
        dhnzVar.getClass();
        this.b = dhnzVar;
        this.c = dhubVar;
        this.d = optional;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r4v2, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x029c  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x02b3  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x02b9  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x02bf  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x02cd  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0308  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0373  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x038a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x027a  */
    @Override // defpackage.dhwc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(dhvy dhvyVar, fcxy fcxyVar) throws Throwable {
        dhvw dhvwVar;
        List list;
        ByteBuffer byteBufferPut;
        Object obj;
        dhzq dhzqVar;
        long j;
        List<?> list2;
        final List list3;
        dhzp dhzpVar;
        Iterator it;
        fdhu fdhuVar;
        dhuh dhuhVarA;
        List list4;
        String str;
        int iHashCode;
        char c;
        int i;
        int i2;
        sfx sfxVar;
        sfr sfrVar;
        fdgl fdglVar;
        sfx sfxVar2;
        sfr sfrVar2;
        dhyd dhydVar;
        dhvy dhvyVar2 = dhvyVar;
        if (fcxyVar instanceof dhvw) {
            dhvwVar = (dhvw) fcxyVar;
            int i3 = dhvwVar.d;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                dhvwVar.d = i3 - Integer.MIN_VALUE;
            } else {
                dhvwVar = new dhvw(this, fcxyVar);
            }
        }
        Object obj2 = dhvwVar.b;
        fcyl fcylVar = fcyl.a;
        int i4 = dhvwVar.d;
        if (i4 == 0) {
            fctl.b(obj2);
            boolean z = dhvyVar2.e;
            if (z) {
                List<etqv> list5 = dhvyVar2.d;
                ArrayList arrayList = new ArrayList(fcva.p(list5, 10));
                for (etqv etqvVar : list5) {
                    etqu etquVar = (etqu) etqvVar.toBuilder();
                    etquVar.getClass();
                    dhnz dhnzVar = this.b;
                    evqs evqsVar = etqvVar.b;
                    evqsVar.getClass();
                    etqw.b(evqs.x(dhnzVar.c(evqsVar, dhvyVar2.b)), etquVar);
                    arrayList.add(etqw.a(etquVar));
                }
                list = arrayList;
            } else {
                list = dhvyVar2.d;
            }
            evqs evqsVar2 = dhvyVar2.c;
            if (evqsVar2.H()) {
                return new dhvl(fcvo.a, null, list, new Closeable() { // from class: dhvv
                    @Override // java.io.Closeable, java.lang.AutoCloseable
                    public final void close() {
                    }
                }, dhvyVar2.g);
            }
            if (z) {
                byte[] bArrC = this.b.c(evqsVar2, dhvyVar2.b);
                ekrd ekrdVar = (ekrd) a.e().h("com/google/android/libraries/abuse/hades/moirai/protections/DefaultProtectionsExtractor", "extractProtections", 60, "DefaultProtectionsExtractor.kt");
                int length = bArrC.length;
                ekrdVar.r("SCAR decrypted with %d bytes.", length);
                byteBufferPut = ByteBuffer.allocateDirect(length).put(bArrC);
            } else {
                byteBufferPut = ByteBuffer.allocateDirect(evqsVar2.d()).put(evqsVar2.o());
            }
            ByteBuffer byteBuffer = byteBufferPut;
            byteBuffer.getClass();
            ((ekrd) a.h().h("com/google/android/libraries/abuse/hades/moirai/protections/DefaultProtectionsExtractor", "extractProtections", 67, "DefaultProtectionsExtractor.kt")).q("Scar starts unpacking.");
            int i5 = fdhq.a;
            Optional optional = this.d;
            long jB = fdhq.b();
            Object obj3 = optional.get();
            dhzt dhztVar = dhvyVar2.a;
            int i6 = dhzr.a;
            Data data = new Data();
            Data data2 = new Data();
            int i7 = dhztVar.a;
            int i8 = dhztVar.b;
            int i9 = dhztVar.c;
            obj = null;
            int i10 = dhztVar.d;
            TartarusKt.loadScarAssets(byteBuffer, 3, i7, i8, i9, i10, data, data2);
            List<?> list6 = data2.getList("assets");
            if (list6 == null || list6.isEmpty()) {
                dhzqVar = null;
                if (dhzqVar != null) {
                    j = jB;
                    ((ekrd) ((dhyc) obj3).a.j().h("com/google/android/libraries/abuse/hades/moirai/tartarus/ClassicTartarusScarUnpacker", "unpackScar", 45, "ClassicTartarusScarUnpacker.kt")).q("No rule script extracted from SCAR.");
                } else {
                    j = jB;
                }
                final dhye dhyeVar = dhzqVar == null ? new dhye(dhzqVar, dhztVar) : null;
                Data data3 = new Data();
                Data data4 = new Data();
                TartarusKt.loadScarAssets(byteBuffer, 2, i7, i8, i9, i10, data3, data4);
                list2 = data4.getList("assets");
                if (list2 != null) {
                    list3 = fcvo.a;
                } else {
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj4 : list2) {
                        obj4.getClass();
                        Data data5 = (Data) obj4;
                        ByteBuffer buffer = data5.getBuffer("model_meta");
                        if (buffer == null) {
                            dhzpVar = null;
                        } else {
                            sfv sfvVar = (sfv) evsn.parseFrom(sfv.a, buffer);
                            sfvVar.getClass();
                            TartarusKt.freeTartarusBuffer(buffer);
                            ByteBuffer buffer2 = data5.getBuffer("model_content");
                            if (buffer2 != null) {
                                dhzpVar = new dhzp(sfvVar, new dhzq(buffer2));
                            }
                        }
                        if (dhzpVar != null) {
                            arrayList2.add(dhzpVar);
                        }
                    }
                    list3 = arrayList2;
                }
                Closeable closeable = new Closeable() { // from class: dhyb
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.io.Closeable, java.lang.AutoCloseable
                    public final void close() {
                        dhye dhyeVar2 = dhyeVar;
                        if (dhyeVar2 != null) {
                            dhyeVar2.a.close();
                        }
                        Iterator it2 = list3.iterator();
                        while (it2.hasNext()) {
                            ((dhzp) it2.next()).b.close();
                        }
                    }
                };
                ArrayList arrayList3 = new ArrayList(fcva.p(list3, 10));
                it = list3.iterator();
                while (it.hasNext()) {
                    dhzp dhzpVar2 = (dhzp) it.next();
                    sfv sfvVar2 = dhzpVar2.a;
                    ByteBuffer byteBuffer2 = dhzpVar2.b.a;
                    String str2 = sfvVar2.b;
                    str2.getClass();
                    String str3 = sfvVar2.c;
                    str3.getClass();
                    int iA = sfu.a(sfvVar2.d);
                    Iterator it2 = it;
                    if (iA == 0) {
                        str = str3;
                    } else {
                        str = str3;
                        String str4 = iA != 1 ? iA != 2 ? "TENSOR" : "IMAGE" : "TEXT";
                        iHashCode = str4.hashCode();
                        if (iHashCode == -1823989671) {
                            if (iHashCode != 2571565) {
                                c = (iHashCode == 69775675 && str4.equals("IMAGE")) ? (char) 1 : (char) 65535;
                            } else if (str4.equals("TEXT")) {
                                c = 0;
                            }
                        } else if (str4.equals("TENSOR")) {
                            c = 2;
                        }
                        if (c != 0) {
                            i = 2;
                            i2 = 1;
                        } else if (c == 1) {
                            i = 2;
                            i2 = 2;
                        } else {
                            if (c != 2) {
                                throw new IllegalArgumentException();
                            }
                            i2 = 3;
                            i = 2;
                        }
                        sfxVar = sfvVar2.e;
                        if (sfxVar == null) {
                            sfxVar = sfx.a;
                        }
                        sfrVar = sfxVar.b;
                        if (sfrVar == null) {
                            sfrVar = sfr.a;
                        }
                        if (1 != (sfrVar.b & 1)) {
                            sfrVar = null;
                        }
                        if (sfrVar == null) {
                            String str5 = sfrVar.c;
                            str5.getClass();
                            fdglVar = new fdgl(str5);
                        } else {
                            fdglVar = null;
                        }
                        sfxVar2 = sfvVar2.e;
                        if (sfxVar2 == null) {
                            sfxVar2 = sfx.a;
                        }
                        sfrVar2 = sfxVar2.b;
                        if (sfrVar2 == null) {
                            sfrVar2 = sfr.a;
                        }
                        if ((i & sfrVar2.b) == 0) {
                            sfrVar2 = null;
                        }
                        arrayList3.add(new dhuk(byteBuffer2, str2, str, i2, fdglVar, sfrVar2 == null ? sfrVar2.d : null));
                        it = it2;
                    }
                    iHashCode = str4.hashCode();
                    if (iHashCode == -1823989671) {
                    }
                    if (c != 0) {
                    }
                    sfxVar = sfvVar2.e;
                    if (sfxVar == null) {
                    }
                    sfrVar = sfxVar.b;
                    if (sfrVar == null) {
                    }
                    if (1 != (sfrVar.b & 1)) {
                    }
                    if (sfrVar == null) {
                    }
                    sfxVar2 = sfvVar2.e;
                    if (sfxVar2 == null) {
                    }
                    sfrVar2 = sfxVar2.b;
                    if (sfrVar2 == null) {
                    }
                    if ((i & sfrVar2.b) == 0) {
                    }
                    arrayList3.add(new dhuk(byteBuffer2, str2, str, i2, fdglVar, sfrVar2 == null ? sfrVar2.d : null));
                    it = it2;
                }
                fdhuVar = new fdhu(new dhyd(arrayList3, dhyeVar, closeable), fdhr.b(j));
                dhnv dhnvVar = dhvyVar2.h;
                evqs evqsVar3 = dhvyVar2.g;
                dhvwVar.e = dhvyVar2;
                dhvwVar.a = list;
                dhvwVar.f = fdhuVar;
                dhvwVar.d = 1;
                dhuhVarA = this.c.a(dhnvVar.b);
                if (dhuhVarA != null) {
                    seq seqVar = (seq) ser.a.createBuilder();
                    boolean z2 = ((dhyd) fdhuVar.a).b == null;
                    ses sesVar = (ses) set.a.createBuilder();
                    sesVar.copyOnWrite();
                    set setVar = (set) sesVar.instance;
                    setVar.b |= 1;
                    setVar.c = z2;
                    long jG = fdhi.g(fdhuVar.b);
                    sesVar.copyOnWrite();
                    set setVar2 = (set) sesVar.instance;
                    setVar2.b |= 2;
                    setVar2.d = jG;
                    seqVar.copyOnWrite();
                    ser serVar = (ser) seqVar.instance;
                    set setVar3 = (set) sesVar.build();
                    setVar3.getClass();
                    serVar.c = setVar3;
                    serVar.b |= 4;
                    evsn evsnVarBuild = seqVar.build();
                    evsnVarBuild.getClass();
                    dhuhVarA.c(dhnvVar, evqsVar3, (ser) evsnVarBuild);
                }
                if (fctx.a != fcylVar) {
                    return fcylVar;
                }
                list4 = list;
            } else {
                Object objN = fcva.N(list6);
                objN.getClass();
                Data data6 = (Data) objN;
                for (Object obj5 : fcva.ac(list6, 1)) {
                    obj5.getClass();
                    ByteBuffer buffer3 = ((Data) obj5).getBuffer("rules");
                    if (buffer3 != null) {
                        TartarusKt.freeTartarusBuffer(buffer3);
                    }
                }
                ByteBuffer buffer4 = data6.getBuffer("rules");
                if (buffer4 != null) {
                    dhzqVar = new dhzq(buffer4);
                }
                if (dhzqVar != null) {
                }
                if (dhzqVar == null) {
                }
                Data data32 = new Data();
                Data data42 = new Data();
                TartarusKt.loadScarAssets(byteBuffer, 2, i7, i8, i9, i10, data32, data42);
                list2 = data42.getList("assets");
                if (list2 != null) {
                }
                Closeable closeable2 = new Closeable() { // from class: dhyb
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.io.Closeable, java.lang.AutoCloseable
                    public final void close() {
                        dhye dhyeVar2 = dhyeVar;
                        if (dhyeVar2 != null) {
                            dhyeVar2.a.close();
                        }
                        Iterator it22 = list3.iterator();
                        while (it22.hasNext()) {
                            ((dhzp) it22.next()).b.close();
                        }
                    }
                };
                ArrayList arrayList32 = new ArrayList(fcva.p(list3, 10));
                it = list3.iterator();
                while (it.hasNext()) {
                }
                fdhuVar = new fdhu(new dhyd(arrayList32, dhyeVar, closeable2), fdhr.b(j));
                dhnv dhnvVar2 = dhvyVar2.h;
                evqs evqsVar32 = dhvyVar2.g;
                dhvwVar.e = dhvyVar2;
                dhvwVar.a = list;
                dhvwVar.f = fdhuVar;
                dhvwVar.d = 1;
                dhuhVarA = this.c.a(dhnvVar2.b);
                if (dhuhVarA != null) {
                }
                if (fctx.a != fcylVar) {
                }
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fdhu fdhuVar2 = dhvwVar.f;
            Object obj6 = dhvwVar.a;
            dhvy dhvyVar3 = dhvwVar.e;
            fctl.b(obj2);
            fdhuVar = fdhuVar2;
            dhvyVar2 = dhvyVar3;
            list4 = obj6;
            obj = null;
        }
        if (fdhuVar == null || (dhydVar = (dhyd) fdhuVar.a) == null) {
            return obj;
        }
        return new dhvl(dhydVar.a, dhydVar.b, list4, dhydVar, dhvyVar2.g);
    }
}
