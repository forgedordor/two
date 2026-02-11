package defpackage;

import android.net.Uri;
import com.google.android.apps.messaging.shared.api.messaging.MessageId;
import com.google.android.apps.messaging.shared.api.messaging.conversation.rbm.RbmConversationId;
import com.google.android.ims.rcsservice.businessinfo.BasePaymentResult;
import j$.time.Instant;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class znu extends owd implements zmp {
    private static final ekrg a = ekrg.c("com/google/android/apps/messaging/conversation2/messagelist/paging/MessageListPagingSource");
    private final dzuc b;
    private final ajma c;
    private final zog d;
    private final zoa e;
    private final zoj f;
    private final zok g;
    private final znz h;
    private final zmu i = new zmu();
    private final znv j;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public znu(dzuc dzucVar, ajma ajmaVar, zog zogVar, zoa zoaVar, zoj zojVar, zok zokVar) {
        this.b = dzucVar;
        this.c = ajmaVar;
        this.d = zogVar;
        this.e = zoaVar;
        this.f = zojVar;
        this.g = zokVar;
        this.h = new znz(ajmaVar);
        this.j = new znv(this, zojVar, ajmaVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void i(dzub dzubVar) {
        this.b.f(dzubVar, ajfo.a, null, dzua.SUCCESS);
        ((ekrd) a.h().h("com/google/android/apps/messaging/conversation2/messagelist/paging/MessageListPagingSource", "onPagingDone", 232, "MessageListPagingSource.kt")).q("MessageListPagingSource load complete.");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final void j(ovx ovxVar) {
        ((ekrd) a.h().h("com/google/android/apps/messaging/conversation2/messagelist/paging/MessageListPagingSource", "logInfo", 374, "MessageListPagingSource.kt")).B("pagingKey: %s, load size: %d", ovxVar.a(), ovxVar.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final void k(ovx ovxVar) {
        ((ekrd) a.j().h("com/google/android/apps/messaging/conversation2/messagelist/paging/MessageListPagingSource", "logWarn", 378, "MessageListPagingSource.kt")).B("pagingKey: %s, load size: %d", ovxVar.a(), ovxVar.b);
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r3v61, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r3v62, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r3v63, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00b5, code lost:
    
        if (r2 != r4) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00ec, code lost:
    
        if (r2 != r4) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0123, code lost:
    
        if (r2 != r4) goto L36;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x038c A[Catch: all -> 0x0767, TryCatch #1 {all -> 0x0767, blocks: (B:74:0x02f6, B:76:0x0308, B:78:0x030f, B:81:0x031c, B:82:0x0322, B:84:0x0328, B:86:0x0350, B:88:0x035f, B:90:0x0365, B:92:0x036b, B:94:0x036f, B:100:0x038c, B:102:0x03a2, B:107:0x03b4, B:105:0x03a7, B:109:0x03cb), top: B:267:0x02f6 }] */
    /* JADX WARN: Removed duplicated region for block: B:106:0x03b2  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x03ed  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v19, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v21 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(ovx ovxVar, fcxy fcxyVar) throws Throwable {
        znt zntVar;
        int i;
        andk andkVar;
        boolean z;
        int i2;
        fcti fctiVar;
        int i3;
        amvy amvyVar;
        amyb amybVarFm;
        ovx ovxVar2;
        ajlt ajltVar;
        ovx ovxVar3;
        int i4;
        ajly ajlyVarA;
        ajly ajlyVarA2;
        int i5;
        int i6;
        int i7;
        fcvx fcvxVar;
        int i8;
        int i9;
        ovx ovxVar4 = ovxVar;
        if (fcxyVar instanceof znt) {
            zntVar = (znt) fcxyVar;
            int i10 = zntVar.e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                zntVar.e = i10 - Integer.MIN_VALUE;
            } else {
                zntVar = new znt(this, fcxyVar);
            }
        }
        Object objC = zntVar.c;
        fcyl fcylVar = fcyl.a;
        int i11 = zntVar.e;
        if (i11 == 0) {
            fctl.b(objC);
            ajly ajlyVar = (ajly) ovxVar4.a();
            ovxVar4.getClass();
            ekrg ekrgVar = a;
            ekrd ekrdVar = (ekrd) ekrgVar.h().h("com/google/android/apps/messaging/conversation2/messagelist/paging/MessageListPagingSource", "computeLimit$third_party_java_src_android_app_bugle_phone_java_com_google_android_apps_messaging_conversation2_messagelist_paging_source_impl_AUTO_DEPS_ORIGINAL", 237, "MessageListPagingSource.kt");
            boolean z2 = ovxVar4 instanceof ovw;
            i = (true != z2 ? 2 : 4) + ovxVar4.b;
            ekrdVar.r("computed limit: %d", i);
            if (z2) {
                j(ovxVar4);
                ((ekrd) ekrgVar.h().h("com/google/android/apps/messaging/conversation2/messagelist/paging/MessageListPagingSource", "loadPage", 143, "MessageListPagingSource.kt")).q("Refresh loading messages");
                eiju eijuVarF = this.c.f(ajlyVar, i);
                eijuVarF.getClass();
                zntVar.a = ovxVar4;
                zntVar.b = i;
                zntVar.e = 1;
                objC = fdxs.c(eijuVarF, zntVar);
            } else if (ovxVar4 instanceof ovv) {
                j(ovxVar4);
                ((ekrd) ekrgVar.h().h("com/google/android/apps/messaging/conversation2/messagelist/paging/MessageListPagingSource", "loadPage", 148, "MessageListPagingSource.kt")).q("Prepend loading messages");
                ajma ajmaVar = this.c;
                ajlyVar.getClass();
                eiju eijuVarG = ajmaVar.g(ajlyVar, i);
                zntVar.a = ovxVar4;
                zntVar.b = i;
                zntVar.e = 2;
                objC = fdxs.c(eijuVarG, zntVar);
            } else {
                if (!(ovxVar4 instanceof ovu)) {
                    throw new fctg();
                }
                j(ovxVar4);
                ((ekrd) ekrgVar.h().h("com/google/android/apps/messaging/conversation2/messagelist/paging/MessageListPagingSource", "loadPage", 154, "MessageListPagingSource.kt")).q("Append loading messages");
                ajma ajmaVar2 = this.c;
                ajlyVar.getClass();
                eiju eijuVarE = ajmaVar2.e(ajlyVar, i);
                zntVar.a = ovxVar4;
                zntVar.b = i;
                zntVar.e = 3;
                objC = fdxs.c(eijuVarE, zntVar);
            }
            return fcylVar;
        }
        if (i11 == 1) {
            int i12 = zntVar.b;
            Object obj = zntVar.a;
            fctl.b(objC);
            i = i12;
            ovxVar4 = obj;
            objC.getClass();
            andkVar = (andk) objC;
        } else if (i11 == 2) {
            int i13 = zntVar.b;
            Object obj2 = zntVar.a;
            fctl.b(objC);
            i = i13;
            ovxVar4 = obj2;
            objC.getClass();
            andkVar = (andk) objC;
        } else {
            if (i11 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i14 = zntVar.b;
            Object obj3 = zntVar.a;
            fctl.b(objC);
            i = i14;
            ovxVar4 = obj3;
            objC.getClass();
            andkVar = (andk) objC;
        }
        zmu zmuVar = this.i;
        ovxVar4.getClass();
        boolean z3 = ovxVar4 instanceof ovw;
        if (z3) {
            zmuVar.a = znx.a(andkVar);
        } else if (znx.a(andkVar) != zmuVar.a) {
            j(ovxVar4);
            ((ekrd) a.h().h("com/google/android/apps/messaging/conversation2/messagelist/paging/MessageListPagingSource", "loadPage", 162, "MessageListPagingSource.kt")).q("Concurrent change prior to invalidation detected. Skipping results.");
            throw new zmq();
        }
        ekgb ekgbVar = andkVar.a;
        int size = ekgbVar.size();
        if (z3) {
            ovw ovwVar = (ovw) ovxVar4;
            Object obj4 = ovwVar.a;
            if (obj4 == null) {
                i2 = 1;
                ((ekrd) a.h().h("com/google/android/apps/messaging/conversation2/messagelist/paging/MessageListPagingSource", "boundsWithoutExtras", 304, "MessageListPagingSource.kt")).t("Computing bounds: refresh key: null, result messages size >= limit: %b", Boolean.valueOf(size >= i));
                if (size >= i) {
                    size = ovwVar.b;
                }
                fctiVar = new fcti(0, Integer.valueOf(size));
                z = z3;
            } else {
                i2 = 1;
                int iA = andkVar.a((ajly) obj4);
                int i15 = ovwVar.b;
                int i16 = i15 % 2;
                int i17 = i15 / 2;
                int iMax = Math.max(0, iA - i17);
                int iMin = Math.min(i17 + iA + i16, size);
                z = z3;
                ekrd ekrdVar2 = (ekrd) a.h().h("com/google/android/apps/messaging/conversation2/messagelist/paging/MessageListPagingSource", "boundsWithoutExtras", 318, "MessageListPagingSource.kt");
                Integer numValueOf = Integer.valueOf(iA);
                Integer numValueOf2 = Integer.valueOf(i16);
                Integer numValueOf3 = Integer.valueOf(iMax);
                Integer numValueOf4 = Integer.valueOf(iMin);
                ekrdVar2.K("Computing bounds: refresh key: %s, idx: %d, adjustOdd: %d, start: %d, end: %d", obj4, numValueOf, numValueOf2, numValueOf3, numValueOf4);
                fctiVar = new fcti(numValueOf3, numValueOf4);
            }
        } else {
            z = z3;
            i2 = 1;
            if (ovxVar4 instanceof ovv) {
                int i18 = size - 1;
                ?? r5 = size >= i ? 1 : 0;
                ((ekrd) a.h().h("com/google/android/apps/messaging/conversation2/messagelist/paging/MessageListPagingSource", "boundsWithoutExtras", 332, "MessageListPagingSource.kt")).t("Computing bounds: result messages size >= limit: %b", Boolean.valueOf((boolean) r5));
                fctiVar = new fcti(Integer.valueOf((int) r5), Integer.valueOf(i18));
            } else {
                if (!(ovxVar4 instanceof ovu)) {
                    throw new fctg();
                }
                ((ekrd) a.h().h("com/google/android/apps/messaging/conversation2/messagelist/paging/MessageListPagingSource", "boundsWithoutExtras", 338, "MessageListPagingSource.kt")).t("Computing bounds: result messages size >= limit: %b", Boolean.valueOf(size >= i));
                if (size >= i) {
                    size--;
                }
                fctiVar = new fcti(1, Integer.valueOf(size));
            }
        }
        int iIntValue = ((Number) fctiVar.a).intValue();
        int iIntValue2 = ((Number) fctiVar.b).intValue();
        ekrg ekrgVar2 = a;
        ekrd ekrdVar3 = (ekrd) ekrgVar2.h().h("com/google/android/apps/messaging/conversation2/messagelist/paging/MessageListPagingSource", "computeListWithNeighbors", 252, "MessageListPagingSource.kt");
        Integer numValueOf5 = Integer.valueOf(iIntValue);
        Integer numValueOf6 = Integer.valueOf(iIntValue2);
        ekrdVar3.J("bounds without extras: [%d, %d], total message count: %d, limit: %d", numValueOf5, numValueOf6, Long.valueOf(znx.a(andkVar)), Integer.valueOf(i));
        long j = andkVar.b;
        int i19 = ((int) j) + iIntValue;
        long j2 = andkVar.c;
        int size2 = (((int) j2) + ekgbVar.size()) - iIntValue2;
        if (size2 < 0) {
            ((ekrd) ekrgVar2.h().h("com/google/android/apps/messaging/conversation2/messagelist/paging/MessageListPagingSource", "computeListWithNeighbors", 264, "MessageListPagingSource.kt")).K("Inconsistent paging results. offset = %d, end = %d, messagesSize = %d, results.itemsBefore = %d, results.itemsAfter = %d", numValueOf5, numValueOf6, Integer.valueOf(ekgbVar.size()), Long.valueOf(j), Long.valueOf(j2));
            k(ovxVar4);
            ((ekrd) ekrgVar2.j().h("com/google/android/apps/messaging/conversation2/messagelist/paging/MessageListPagingSource", "computeListWithNeighbors", 274, "MessageListPagingSource.kt")).q("itemsAfter is negative. Resetting to zero.");
            size2 = 0;
        }
        zok zokVar = this.g;
        zoj zojVar = this.f;
        ovxVar4.getClass();
        eieu eieuVarA = eiiy.a("MessageListGroupingProcessor#groupMessages");
        try {
            ekqh it = ekgbVar.subList(iIntValue, iIntValue2).iterator();
            it.getClass();
            fcvx fcvxVar2 = new fcvx(it);
            if (!z) {
                i3 = 0;
            } else if (((ovw) ovxVar4).a == null) {
                zojVar.c = (ajlt) fcva.Q(ekgbVar, iIntValue);
                i3 = 0;
            } else {
                i3 = i2;
            }
            fcww fcwwVar = new fcww((byte[]) null);
            while (fcvxVar2.hasNext()) {
                fcvv fcvvVar = (fcvv) fcvxVar2.next();
                int i20 = iIntValue;
                int i21 = fcvvVar.a;
                ajlt ajltVar2 = (ajlt) fcvvVar.b;
                int i22 = i21 + i20;
                ajlt ajltVar3 = (ajlt) fcva.Q(ekgbVar, i22 - 1);
                int i23 = iIntValue2;
                ajlt ajltVar4 = (ajlt) fcva.Q(ekgbVar, i22 + 1);
                if (i3 != 0) {
                    ajltVar2.getClass();
                    i7 = i3;
                    MessageId messageIdB = ajltVar2.b();
                    fcvxVar = fcvxVar2;
                    ajlt ajltVar5 = zojVar.c;
                    if (!fdbq.f(messageIdB, ajltVar5 != null ? ajltVar5.b() : null)) {
                        if (zojVar.c != null) {
                            Instant instantO = ajltVar2.o();
                            ajlt ajltVar6 = zojVar.c;
                            ajltVar6.getClass();
                            if (instantO.isBefore(ajltVar6.o())) {
                            }
                            if (i8 == 0) {
                                i9 = i8;
                                if (!((eoth) ((armb) zojVar.a).a.b()).a("bugle.disable_grouping_on_prepend_load") || !(ovxVar4 instanceof ovv)) {
                                    ajltVar2.getClass();
                                    fcwwVar.add(zojVar.a(ajltVar2, ajltVar3, ajltVar4));
                                    iIntValue = i20;
                                    i3 = i9;
                                    iIntValue2 = i23;
                                    fcvxVar2 = fcvxVar;
                                }
                            } else {
                                i9 = i8;
                            }
                            ahnx ahnxVar = zojVar.d;
                            ajltVar2.getClass();
                            fcwwVar.add(ahnxVar.a(ajltVar2, ajltVar3, ajltVar4));
                            iIntValue = i20;
                            i3 = i9;
                            iIntValue2 = i23;
                            fcvxVar2 = fcvxVar;
                        }
                    }
                    i8 = 0;
                    if (i8 == 0) {
                    }
                    ahnx ahnxVar2 = zojVar.d;
                    ajltVar2.getClass();
                    fcwwVar.add(ahnxVar2.a(ajltVar2, ajltVar3, ajltVar4));
                    iIntValue = i20;
                    i3 = i9;
                    iIntValue2 = i23;
                    fcvxVar2 = fcvxVar;
                } else {
                    i7 = i3;
                    fcvxVar = fcvxVar2;
                }
                i8 = i7;
                if (i8 == 0) {
                }
                ahnx ahnxVar22 = zojVar.d;
                ajltVar2.getClass();
                fcwwVar.add(ahnxVar22.a(ajltVar2, ajltVar3, ajltVar4));
                iIntValue = i20;
                i3 = i9;
                iIntValue2 = i23;
                fcvxVar2 = fcvxVar;
            }
            int i24 = iIntValue;
            int i25 = iIntValue2;
            List listA = fcva.a(fcwwVar);
            fczl.a(eieuVarA, null);
            int i26 = i25 + 1;
            ajlt ajltVar7 = i26 < ekgbVar.size() ? (ajlt) ekgbVar.get(i26) : null;
            listA.getClass();
            if (i24 <= 0 && !listA.isEmpty() && !(zokVar.c instanceof RbmConversationId)) {
                amvr amvrVarG = ((ymx) listA.get(0)).a().g();
                if ((amvrVarG instanceof amvy) && (amybVarFm = (amvyVar = (amvy) amvrVarG).fm()) != null && !amybVarFm.b() && amybVarFm.f() && !amybVarFm.e() && dhhi.a(zokVar.b) && fdbq.f(amvyVar.e(), Uri.EMPTY) && amvyVar.d() == null) {
                    ekrg ekrgVar3 = zok.a;
                    ((ekrd) ekrgVar3.h().h("com/google/android/apps/messaging/conversation2/messagelist/paging/hiding/MessageListHider", "maybeHideLatestMessage", 42, "MessageListHider.kt")).q("Hiding the latest message until it's ready for display.");
                    fcww fcwwVar2 = new fcww((byte[]) null);
                    fcww fcwwVar3 = (fcww) listA;
                    int i27 = fcwwVar3.c;
                    int i28 = i2;
                    int i29 = 0;
                    while (i28 < i27) {
                        ekrg ekrgVar4 = ekrgVar3;
                        int i30 = i28 + 1;
                        if (i29 == 0) {
                            ajltVar = ajltVar7;
                            if (!(((ymx) listA.get(i28)).a() instanceof zjm)) {
                                i4 = i27;
                                ovxVar3 = ovxVar4;
                                ((ekrd) ekrgVar4.h().h("com/google/android/apps/messaging/conversation2/messagelist/paging/hiding/MessageListHider", "maybeHideLatestMessage", 49, "MessageListHider.kt")).r("latestVisibleIndex = %d", i28);
                                fcwwVar2.add(zokVar.d.a(((ymx) listA.get(i28)).a(), null, i28 == fcwwVar3.c + (-1) ? ajltVar : ((ymx) listA.get(i30)).a()));
                                i29 = i2;
                            }
                            i28 = i30;
                            ekrgVar3 = ekrgVar4;
                            i27 = i4;
                            ajltVar7 = ajltVar;
                            ovxVar4 = ovxVar3;
                        } else {
                            ajltVar = ajltVar7;
                        }
                        ovxVar3 = ovxVar4;
                        i4 = i27;
                        fcwwVar2.add(listA.get(i28));
                        i28 = i30;
                        ekrgVar3 = ekrgVar4;
                        i27 = i4;
                        ajltVar7 = ajltVar;
                        ovxVar4 = ovxVar3;
                    }
                    ovxVar2 = ovxVar4;
                    listA = fcva.a(fcwwVar2);
                } else {
                    ovxVar2 = ovxVar4;
                }
            }
            znq znqVar = new znq(listA, i19, size2);
            List list = znqVar.a;
            int i31 = znqVar.b;
            int i32 = znqVar.c;
            if (list.isEmpty() || i32 == 0) {
                ajlyVarA = null;
            } else {
                ymx ymxVar = (ymx) list.get(((fcww) list).c - 1);
                if (ymxVar.d()) {
                    ((ekrd) a.j().h("com/google/android/apps/messaging/conversation2/messagelist/paging/MessageListPagingSource", "computeKeyPair", 355, "MessageListPagingSource.kt")).q("generating a nextKey despite last entry is earliest (next == null)");
                }
                ajlyVarA = this.c.a(ymxVar.a());
            }
            if (list.isEmpty() || i31 == 0) {
                ajlyVarA2 = null;
            } else {
                ymx ymxVar2 = (ymx) list.get(0);
                if (ymxVar2.e()) {
                    ((ekrd) a.j().h("com/google/android/apps/messaging/conversation2/messagelist/paging/MessageListPagingSource", "computeKeyPair", 366, "MessageListPagingSource.kt")).q("generating a prevKey despite 1st entry is latest (prev == null)");
                }
                ajlyVarA2 = this.c.a(ymxVar2.a());
            }
            znr znrVar = new znr(ajlyVarA2, ajlyVarA);
            ajly ajlyVar2 = znrVar.a;
            ajly ajlyVar3 = znrVar.b;
            j(ovxVar2);
            ((ekrd) a.h().h("com/google/android/apps/messaging/conversation2/messagelist/paging/MessageListPagingSource", "loadPage", 172, "MessageListPagingSource.kt")).K("got %d messages. prev: %s, next: %s, beforeCount: %d, afterCount: %d", new Integer(((fcww) list).c), ajlyVar2, ajlyVar3, new Integer(i31), new Integer(i32));
            owb owbVar = new owb(list, ajlyVar2, ajlyVar3, i31, i32);
            znz znzVar = this.h;
            ovxVar2.getClass();
            if (((Boolean) vcv.b.e()).booleanValue()) {
                synchronized (znzVar) {
                    ovx ovxVar5 = ovxVar2;
                    if (ovxVar5 instanceof ovw) {
                        List list2 = owbVar.b;
                        if (!list2.isEmpty()) {
                            ajma ajmaVar3 = znzVar.a;
                            znzVar.b = ajmaVar3.a(((ymx) fcva.S(list2)).a());
                            znzVar.c = ajmaVar3.a(((ymx) fcva.N(list2)).a());
                        }
                    } else if (ovxVar5 instanceof ovv) {
                        ajly ajlyVar4 = znzVar.c;
                        if (ajlyVar4 == null) {
                            throw new IllegalStateException("maxKey must be not null through a refresh to reach a prepend");
                        }
                        ajma ajmaVar4 = znzVar.a;
                        List list3 = owbVar.b;
                        ajly ajlyVarA3 = ajmaVar4.a(((ymx) fcva.S(list3)).a());
                        if (ajlyVarA3.compareTo(ajlyVar4) <= 0) {
                            throw new IllegalStateException(a.i(ajlyVar4, ajlyVarA3, "expected ", " > "));
                        }
                        znzVar.c = ajmaVar4.a(((ymx) fcva.N(list3)).a());
                    } else {
                        if (!(ovxVar5 instanceof ovu)) {
                            throw new fctg();
                        }
                        ajly ajlyVar5 = znzVar.b;
                        if (ajlyVar5 == null) {
                            throw new IllegalStateException("minKey must be not null through a refresh to reach an append");
                        }
                        ajma ajmaVar5 = znzVar.a;
                        List list4 = owbVar.b;
                        ajly ajlyVarA4 = ajmaVar5.a(((ymx) fcva.N(list4)).a());
                        if (ajlyVar5.compareTo(ajlyVarA4) <= 0) {
                            throw new IllegalStateException(a.i(ajlyVarA4, ajlyVar5, "expected ", " > "));
                        }
                        znzVar.b = ajmaVar5.a(((ymx) fcva.S(list4)).a());
                    }
                }
                List list5 = owbVar.b;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Object obj5 : list5) {
                    String strA = ((ymx) obj5).a().b().a();
                    Object arrayList = linkedHashMap.get(strA);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        linkedHashMap.put(strA, arrayList);
                    }
                    ((List) arrayList).add(obj5);
                }
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    int i33 = i2;
                    if (((List) entry.getValue()).size() > i33) {
                        linkedHashMap2.put(entry.getKey(), entry.getValue());
                    }
                    i2 = i33;
                }
                if (!linkedHashMap2.isEmpty()) {
                    linkedHashMap2.toString();
                    throw new IllegalStateException("Expected no repeated Ids, found ".concat(linkedHashMap2.toString()));
                }
                if (owbVar.c == null && (i6 = owbVar.e) != 0) {
                    throw new IllegalStateException(a.e(i6, "prevKey must be not null since there still are ", " message(s) before."));
                }
                if (owbVar.d == null && (i5 = owbVar.f) != 0) {
                    throw new IllegalStateException(a.e(i5, "nextKey must be not null since there still are ", " message(s) after."));
                }
            }
            zoa zoaVar = this.e;
            if (zoaVar.a > 0) {
                zog zogVar = this.d;
                auvw.k(zogVar.b, null, null, new zoc(zogVar, null), 3);
            }
            zoaVar.a = 0;
            return owbVar;
        } finally {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.owd
    public final /* bridge */ /* synthetic */ Object b(owe oweVar) {
        Integer num = oweVar.b;
        ajly ajlyVarB = num != null ? this.c.b(num) : null;
        ((ekrd) a.h().h("com/google/android/apps/messaging/conversation2/messagelist/paging/MessageListPagingSource", "getRefreshKey", 69, "MessageListPagingSource.kt")).D("Refreshing from key %s and and position %d", ajlyVarB, num);
        return ajlyVarB;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:63:0x0177 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0090 A[Catch: all -> 0x016c, TRY_LEAVE, TryCatch #5 {all -> 0x016c, blocks: (B:38:0x0086, B:40:0x0090, B:44:0x009f, B:47:0x00d1, B:49:0x00e8, B:50:0x0105, B:51:0x011a, B:53:0x0131, B:54:0x014e), top: B:75:0x0086 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x009f A[Catch: all -> 0x016c, TRY_ENTER, TRY_LEAVE, TryCatch #5 {all -> 0x016c, blocks: (B:38:0x0086, B:40:0x0090, B:44:0x009f, B:47:0x00d1, B:49:0x00e8, B:50:0x0105, B:51:0x011a, B:53:0x0131, B:54:0x014e), top: B:75:0x0086 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Type inference failed for: r13v0, types: [znu] */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v3, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r15v8, types: [eieu] */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.lang.Object] */
    @Override // defpackage.owd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(ovx ovxVar, fcxy fcxyVar) throws Throwable {
        zns znsVar;
        ?? H;
        dzub dzubVarD;
        eieu eieuVar;
        Exception e;
        dzub dzubVar;
        Throwable th;
        Object ovzVar;
        if (fcxyVar instanceof zns) {
            znsVar = (zns) fcxyVar;
            int i = znsVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                znsVar.d = i - Integer.MIN_VALUE;
            } else {
                znsVar = new zns(this, fcxyVar);
            }
        }
        Object obj = znsVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = znsVar.d;
        try {
            if (i2 == 0) {
                fctl.b(obj);
                if (!eicg.b(znsVar.u())) {
                    throw new IllegalStateException("TikTok trace may not live through suspension without TikTok provided CoroutineContext");
                }
                H = eiiy.h("MessageListPagingSource#load");
                try {
                    dzubVarD = this.b.d();
                    try {
                        znsVar.a = ovxVar;
                        znsVar.f = H;
                        znsVar.e = dzubVarD;
                        znsVar.d = 1;
                        Object objA = a(ovxVar, znsVar);
                        if (objA == fcylVar) {
                            return fcylVar;
                        }
                        eieuVar = H;
                        obj = objA;
                        dzubVar = dzubVarD;
                        dzubVar.getClass();
                        i(dzubVar);
                        fczl.a(eieuVar, null);
                        return obj;
                    } catch (Exception e2) {
                        eieuVar = H;
                        e = e2;
                        if (fdlw.h(znsVar.u())) {
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    try {
                        throw th;
                    } catch (Throwable th4) {
                        fczl.a(H, th);
                        throw th4;
                    }
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                dzubVar = znsVar.e;
                eieuVar = znsVar.f;
                ?? r5 = znsVar.a;
                try {
                    fctl.b(obj);
                    dzubVar.getClass();
                    i(dzubVar);
                    fczl.a(eieuVar, null);
                    return obj;
                } catch (Exception e3) {
                    e = e3;
                    dzubVarD = dzubVar;
                    ovxVar = r5;
                    try {
                        if (fdlw.h(znsVar.u())) {
                            ovy ovyVar = new ovy(e);
                            dzubVarD.getClass();
                            i(dzubVarD);
                            fczl.a(eieuVar, null);
                            return ovyVar;
                        }
                        k(ovxVar);
                        ekrg ekrgVar = a;
                        ((ekrd) ekrgVar.j().h("com/google/android/apps/messaging/conversation2/messagelist/paging/MessageListPagingSource", "load", 87, "MessageListPagingSource.kt")).q("Couldn't load messages");
                        ((ekrd) ekrgVar.j().h("com/google/android/apps/messaging/conversation2/messagelist/paging/MessageListPagingSource", "load", 88, "MessageListPagingSource.kt")).p(e);
                        if (e instanceof zmq) {
                            zog zogVar = this.d;
                            fdjx fdjxVar = zogVar.b;
                            auvw.k(fdjxVar, null, null, new zob(zogVar, null), 3);
                            zoa zoaVar = this.e;
                            zoaVar.a();
                            if (zoaVar.b()) {
                                ((ekrd) ekrgVar.j().h("com/google/android/apps/messaging/conversation2/messagelist/paging/MessageListPagingSource", "handlePagingError", BasePaymentResult.ERROR_REQUEST_CONNECTION_FAILED, "MessageListPagingSource.kt")).q("Number of retries is over limit, returning loading error.");
                                auvw.k(fdjxVar, null, null, new zoe(zogVar, null), 3);
                                ovzVar = new ovy(e);
                            } else {
                                ((ekrd) ekrgVar.j().h("com/google/android/apps/messaging/conversation2/messagelist/paging/MessageListPagingSource", "handlePagingError", 206, "MessageListPagingSource.kt")).q("Paging error encountered. Retrying with source invalidation.");
                                ovzVar = new ovz();
                            }
                        } else {
                            zog zogVar2 = this.d;
                            fdjx fdjxVar2 = zogVar2.b;
                            auvw.k(fdjxVar2, null, null, new zod(zogVar2, null), 3);
                            zoa zoaVar2 = this.e;
                            zoaVar2.a();
                            if (zoaVar2.b()) {
                                ((ekrd) ekrgVar.j().h("com/google/android/apps/messaging/conversation2/messagelist/paging/MessageListPagingSource", "handlePagingError", 214, "MessageListPagingSource.kt")).q("Number of retries is over limit, returning loading error.");
                                auvw.k(fdjxVar2, null, null, new zof(zogVar2, null), 3);
                                ovzVar = new ovy(e);
                            } else {
                                ((ekrd) ekrgVar.j().h("com/google/android/apps/messaging/conversation2/messagelist/paging/MessageListPagingSource", "handlePagingError", 218, "MessageListPagingSource.kt")).q("Paging error encountered. Retrying with source invalidation.");
                                ovzVar = new ovz();
                            }
                        }
                        dzubVarD.getClass();
                        i(dzubVarD);
                        fczl.a(eieuVar, null);
                        return ovzVar;
                    } catch (Throwable th5) {
                        th = th5;
                    }
                } catch (Throwable th6) {
                    th = th6;
                }
            }
            th = th;
            dzubVar = dzubVarD;
            dzubVar.getClass();
            i(dzubVar);
            throw th;
        } catch (Throwable th7) {
            th = th7;
            H = fcylVar;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.j.close();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.owd
    public final boolean d() {
        return true;
    }
}
