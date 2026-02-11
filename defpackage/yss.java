/* Decompiled by CFR (replacing failed JADX output) */

/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.net.Uri
 *  eoqg
 */
import android.content.Context;
import android.net.Uri;
import com.google.android.apps.messaging.shared.api.messaging.MessageId;
import com.google.common.util.concurrent.ListenableFuture;
import j$.util.Optional;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;

public final class yss
implements ysa {
    private static final ekrg f = ekrg.c("com/google/android/apps/messaging/conversation2/messagelist/message/bubble/content/MessageBubbleContentUiAdapterImpl");
    private final ytd A;
    private final cqmb B;
    private final aqvj C;
    private final arvu D;
    public final Context a;
    public final fdjx b;
    public final fdjx c;
    public final ajmh d;
    public final aqkb e;
    private final you g;
    private final yns h;
    private final yvq i;
    private final yxf j;
    private final zgh k;
    private final yol l;
    private final zih m;
    private final zdm n;
    private final yrw o;
    private final zds p;
    private final eygg q;
    private final zce r;
    private final fcsu s;
    private final fcsu t;
    private final ytj u;
    private final zcj v;
    private final apwf w;
    private final apql x;
    private final cliy y;
    private final fcsu z;

    public yss(Context context, fdjx fdjx2, fdjx fdjx3, ajmh ajmh2, you you2, yns yns2, yvq yvq2, yxf yxf2, zgh zgh2, yol yol2, zih zih2, zdm zdm2, yrw yrw2, zds zds2, eygg eygg2, zce zce2, fcsu fcsu2, fcsu fcsu3, ytj ytj2, zcj zcj2, fcsu fcsu4, apwf apwf2, apql apql2, cliy cliy2, fcsu fcsu5, ytd ytd2, cqmb cqmb2, aqvj aqvj2, aqkb aqkb2, arvu arvu2, aqvp aqvp2) {
        context.getClass();
        fdjx2.getClass();
        fdjx3.getClass();
        ajmh2.getClass();
        you2.getClass();
        yvq2.getClass();
        zih2.getClass();
        eygg2.getClass();
        fcsu2.getClass();
        fcsu3.getClass();
        fcsu4.getClass();
        apql2.getClass();
        cliy2.getClass();
        fcsu5.getClass();
        cqmb2.getClass();
        arvu2.getClass();
        aqvp2.getClass();
        this.a = context;
        this.b = fdjx2;
        this.c = fdjx3;
        this.d = ajmh2;
        this.g = you2;
        this.h = yns2;
        this.i = yvq2;
        this.j = yxf2;
        this.k = zgh2;
        this.l = yol2;
        this.m = zih2;
        this.n = zdm2;
        this.o = yrw2;
        this.p = zds2;
        this.q = eygg2;
        this.r = zce2;
        this.s = fcsu2;
        this.t = fcsu3;
        this.u = ytj2;
        this.v = zcj2;
        this.w = apwf2;
        this.x = apql2;
        this.y = cliy2;
        this.z = fcsu5;
        this.A = ytd2;
        this.B = cqmb2;
        this.C = aqvj2;
        this.e = aqkb2;
        this.D = arvu2;
    }

    private static final boolean e(amwm object) {
        object = object.b();
        object.getClass();
        return fdgn.t((String)object, "image");
    }

    @Override
    public final auyl a(fdjx object, yrz object2) {
        Object object3;
        Object object4;
        Object object5 = ((yrz)object2).a;
        boolean bl = ykm.t((ajlt)object5);
        Object object6 = object5.c();
        boolean bl2 = ykm.r((ajlt)object5);
        Object object7 = object5.e();
        object7 = object7 != null ? this.v.a((fdjx)object, (ajmx)object7, null) : null;
        Object object8 = ((yrz)object2).h;
        boolean bl3 = ((yrz)object2).c;
        Object object9 = ((yrz)object2).b;
        boolean bl4 = ((yrz)object2).l;
        if (object9 instanceof amwl) {
            object = f.j();
            object.X(eksq.a, "BugleMessageView");
            object2 = (ekrd)object.h("com/google/android/apps/messaging/conversation2/messagelist/message/bubble/content/MessageBubbleContentUiAdapterImpl", "createUnsupportedAttachmentContentUiData", 536, "MessageBubbleContentUiAdapterImpl.kt");
            object = object9.b();
            object7 = object9.getClass();
            int n = fdcj.a;
            object2.D("Found unsupported attachment content type: %s, %s", object, new fdbi((Class)object7));
            return new auxq(new ysj(this, bl4, (String)object8, bl3));
        }
        boolean bl5 = object9 instanceof amsv;
        if (bl5 && (object4 = (object3 = (amsv)object9).fm()) != null && object4.b()) {
            return ykk.a((ynv)this.t.b(), new ynu(bl4, (amsv)object3, bl3, (String)object8));
        }
        if (((cljh)((Object)this.y.h().c())).a() && bl5 && ((object3 = (object4 = (amsv)object9).fm()) != null && !object3.f() || (object3 = object4.fm()) != null && object3.c()) && !bl2) {
            return ykk.a((ynz)this.z.b(), new yob((amsv)object4, bl3, (String)object8, bl4));
        }
        if (object9 instanceof amtr && this.D.a()) {
            object = this.o;
            object2 = new yrp((amtr)object9, bl3, (String)object8, bl4, ykm.a((ajlt)object5));
            object = ((yrw)object).a.b;
            long l = ((yrp)object2).d;
            object7 = l;
            object = object.containsKey(object7) ? (auyl)object.remove(object7) : null;
            if (object != null) {
                return auyp.b(new yrv(fdqq.a((fdpl)object), (yrp)object2), yrw.a((yrp)object2, (dkgq)object.b()));
            }
            return new auxq(new yrq((yrp)object2));
        }
        boolean bl6 = object5 instanceof ajmy;
        object3 = ((yrz)object2).f;
        boolean bl7 = ((yrz)object2).e;
        object4 = ((yrz)object2).d;
        if (object9 instanceof amwf) {
            Object object10;
            Object object11;
            Object object12;
            if (((eoth)((aqvf)this.C).a.b()).a("bugle.enable_emoji_bubble")) {
                object12 = (amwf)object9;
                object11 = object12.c();
                object10 = this.B;
                if (((cqmb)object10).f() && object11 != null && object11.length() != 0 && ((cqmb)object10).g((CharSequence)object11)) {
                    object9 = this.A;
                    bl5 = object5.e() != null;
                    object = object7 != null ? (dkzl)object7.b() : null;
                    object2 = this.x.a() && ((yrz)object2).j ? this.r.a((ajlt)object5) : null;
                    return ((ytd)object9).a(new ysx((amwf)object12, bl3, (String)object8, bl4, new ysb(this, (ajlt)object5), bl, bl2, bl5, (dkzl)object, (dkpc)object2));
                }
            }
            object12 = this.k;
            object11 = (amwf)object9;
            boolean bl8 = ykm.n((ajlt)object5);
            boolean bl9 = ykm.y((ajlt)object5);
            boolean bl10 = ykm.z((ajlt)object5);
            bl5 = true;
            boolean bl11 = ykm.l((ajlt)object5);
            boolean bl12 = ykm.m((ajlt)object5);
            if (object5.e() == null) {
                bl5 = false;
            }
            object10 = object5.b();
            object9 = this.x.a() && ((yrz)object2).j ? this.r.a((ajlt)object5) : null;
            object7 = object7 != null ? (dkzl)object7.b() : null;
            boolean bl13 = ((yrz)object2).k;
            return ((zgh)object12).a((fdjx)object, new zfd((amwf)object11, bl3, bl2, (String)object8, bl4, bl7, bl, bl6, bl8, bl9, bl10, bl11, bl12, (ynj)object4, (ajmb)object6, new ysc(this, (ajlt)object5), new ysd(this, (ajlt)object5), bl5, (bvdk)((Object)object3), (MessageId)object10, (dkpc)object9, (dkzl)object7, bl13, 0x200000));
        }
        boolean bl14 = ((yrz)object2).i;
        bl5 = object9 instanceof amvy;
        if (bl5 && yss.e((amwm)object9)) {
            object = this.i;
            object2 = (amvy)object9;
            return ((yvq)object).c(new ytz((ajlt)object5, bl2, object2.d(), bl7, bl14, bl4, (amwm)object2, bl3, (String)object8));
        }
        if (object9 instanceof amwm && yss.e((amwm)(object7 = (amwm)object9))) {
            return this.i.c(new ytz((ajlt)object5, bl2, null, bl7, bl14, bl4, (amwm)object7, bl3, (String)object8));
        }
        if (bl5) {
            object7 = ((amwm)object9).b();
            object7.getClass();
            if (fdgn.t((String)object7, "video")) {
                object2 = this.m;
                object = new zgp((ajlt)object5, bl2, bl4, bl7, bl14, (amvy)object9, bl3, (String)object8);
                object4 = ((zgp)object).e;
                object8 = object4.e();
                object5 = object4.d();
                object3 = object4.b();
                object7 = object4.f();
                object7 = fcva.g(object7.getWidth(), object7.getHeight());
                int n = ((Number)object7.get(0)).intValue();
                int n2 = ((Number)object7.get(1)).intValue();
                object9 = ((zgp)object).a;
                object6 = object9.b();
                object7 = zih.a;
                Object object13 = (ekrd)((ekqs)object7).h().h("com/google/android/apps/messaging/conversation2/messagelist/message/bubble/video2/VideoBubbleUiAdapter", "createUiDataFlow", 152, "VideoBubbleUiAdapter.kt");
                Object object14 = object6.a();
                Object object15 = cqcy.a(object8);
                Integer n3 = n;
                Integer n4 = n2;
                object13.K("Created video bubble 2 UI data for messageId = %s, uri=%s, previewUri=%s, %sx%s", object14, object15, object5, n3, n4);
                object15 = object4.fm();
                object4 = object4.k();
                object4.getClass();
                object4 = (Long)fdct.b((Optional)object4);
                long l = object4 != null ? (Long)object4 : 0L;
                object13 = ((zgp)object).g;
                bl5 = ((zgp)object).f;
                object14 = new zht((zih)object2, (zgp)object, (Uri)object5, (Uri)object8);
                Object object16 = ((zih)object2).k;
                Object object17 = ((zih)object2).m;
                object4 = ((zih)object2).o;
                object16 = new dker(object16.a(), object17.a(), object4.a(), 10);
                object4 = ((zih)object2).d;
                String string = object4.getString(2132085468);
                string.getClass();
                object17 = object4.getString(2132085471);
                object17.getClass();
                object3 = new zgy((Uri)object8, (amyb)object15, (zih)object2, (zgp)object, (String)object3);
                zhj zhj2 = new zhj((zgp)object, (zih)object2);
                object8 = new zij((Uri)object8, (Uri)object5, l, null, zgq.e, string, (String)object17, (djse)object14, (dker)object16, (String)object13, bl5, n3, n4, 2, (fdae)object3, zhj2);
                if (object15 == null) {
                    ((ekrd)((ekqs)object7).e().h("com/google/android/apps/messaging/conversation2/messagelist/message/bubble/video2/VideoBubbleUiAdapter", "createUiDataFlow", 274, "VideoBubbleUiAdapter.kt")).D("Video bubble with messageId = %s is in %s state without progress", object6.a(), (Object)((zij)object8).e);
                    return new auxq(new zhk((zih)object2, (zij)object8, (zgp)object));
                }
                if (fdbq.f(((zij)object8).a, Uri.EMPTY) && ((zij)object8).b == null) {
                    object5 = object9.b();
                    object9 = fdvf.a(object8);
                    if (object15.g()) {
                        object = zij.k((zij)object8, null, zgq.b, null, null, new zhp((zih)object2, (MessageId)object5), new zhq(), 327647);
                        if (!((zih)object2).u.contains(object5)) {
                            object = zij.k((zij)object8, null, zgq.a, null, null, null, new zhe((zih)object2, (fduf)object9, (MessageId)object5, (zij)object), 393183);
                        }
                        object9.f(object);
                    } else if (!object15.f()) {
                        object = zgq.b;
                        object4 = object4.getString(2132085476);
                        object4.getClass();
                        object9.f(zij.k((zij)object8, null, (zgq)((Object)object), null, (String)object4, new zhr((zih)object2, (MessageId)object5), new zgz(), 327519));
                    } else if (!dhhi.a((Context)object4)) {
                        object = zgq.c;
                        object6 = object4.getString(2132085474);
                        object6.getClass();
                        object4 = object4.getString(2132085465);
                        object4.getClass();
                        object9.f(zij.k((zij)object8, null, (zgq)((Object)object), (String)object6, (String)object4, new zha((zih)object2, (MessageId)object5), null, 458527));
                    } else if (object15.e()) {
                        object6 = zgq.d;
                        object = object4.getString(2132085466);
                        object.getClass();
                        object4 = object4.getString(2132085465);
                        object4.getClass();
                        object9.f(zij.k((zij)object8, null, (zgq)((Object)object6), (String)object, (String)object4, new zhb((zih)object2, (MessageId)object5), null, 458527));
                    } else {
                        object6 = zgq.b;
                        object = object4.getString(2132085466);
                        object.getClass();
                        object4 = object4.getString(2132085465);
                        object4.getClass();
                        object = zij.k((zij)object8, null, (zgq)((Object)object6), (String)object, (String)object4, new zhc((zih)object2, (MessageId)object5), new zhd(), 327455);
                        if (!((zih)object2).u.contains(object5)) {
                            object = zij.k((zij)object8, null, zgq.a, null, null, null, new zhe((zih)object2, (fduf)object9, (MessageId)object5, (zij)object), 393183);
                        }
                        object9.f(object);
                    }
                    ((ekrd)((ekqs)object7).e().h("com/google/android/apps/messaging/conversation2/messagelist/message/bubble/video2/VideoBubbleUiAdapter", "getNotDisplayableUiData", 521, "VideoBubbleUiAdapter.kt")).D("Video bubble with messageId = %s is in %s state without progressBarOverlay", object5.a(), (Object)((zgr)object9.c()).e());
                    return auyp.a((fdvc)object9);
                }
                object5 = ((zih)object2).c;
                ((zih)object2).u.remove(object9.b());
                object5 = ((yya)((zih)object2).f.b()).b((fdjx)object5, new yxg((ajlt)object9));
                if (object5 == null) {
                    ((ekrd)((ekqs)object7).e().h("com/google/android/apps/messaging/conversation2/messagelist/message/bubble/video2/VideoBubbleUiAdapter", "getDisplayableUiData", 395, "VideoBubbleUiAdapter.kt")).D("Video bubble with messageId = %s is in %s state without progressBarOverlay", object9.b().a(), (Object)((zij)object8).e);
                    return new auxq(new zhl((zij)object8));
                }
                return auyp.b(new zhw(fdqq.a((fdpl)object5), (zgp)object, (zij)object8, (zih)object2), ((zih)object2).a((zij)object8, (zgp)object));
            }
        }
        if (object9 instanceof amsy) {
            object7 = this.g;
            object9 = (amsy)object9;
            object2 = this.x.a() && ((yrz)object2).j ? this.r.a((ajlt)object5) : null;
            object2 = new yon((amsy)object9, bl3, (String)object8, bl4, (ajlt)object5, (ynj)object4, bl, bl2, (dkpc)object2);
            return ((you)object7).a((fdjx)object, (yon)object2);
        }
        if (object9 instanceof uhw) {
            object7 = this.g;
            object9 = new ysm((amvr)object9);
            object2 = this.x.a() && ((yrz)object2).j ? this.r.a((ajlt)object5) : null;
            return ((you)object7).a((fdjx)object, new yon((amsy)object9, bl3, (String)object8, bl4, (ajlt)object5, (ynj)object4, bl, bl2, (dkpc)object2));
        }
        if (object9 instanceof amvp) {
            object7 = this.h;
            object9 = (amvp)object9;
            object = this.x.a() && ((yrz)object2).j ? this.r.a((ajlt)object5) : null;
            return ykk.a((ykl)object7, new ynp((ajlt)object5, (amvp)object9, bl3, (String)object8, bl4, bl2, (dkpc)object));
        }
        if (object9 instanceof amwa) {
            object7 = this.k;
            yse yse2 = new yse((amvr)object9);
            boolean bl15 = ykm.n((ajlt)object5);
            boolean bl16 = ykm.y((ajlt)object5);
            bl14 = ykm.z((ajlt)object5);
            bl5 = ykm.l((ajlt)object5);
            boolean bl17 = ykm.m((ajlt)object5);
            object9 = object5.b();
            object2 = this.x.a() && ((yrz)object2).j ? this.r.a((ajlt)object5) : null;
            return ((zgh)object7).a((fdjx)object, new zfd(yse2, bl3, bl2, (String)object8, bl4, bl7, bl, bl6, bl15, bl16, bl14, bl5, bl17, (ynj)object4, (ajmb)object6, new ysf(this, (ajlt)object5), null, false, (bvdk)((Object)object3), (MessageId)object9, (dkpc)object2, null, false, 0xE30000));
        }
        if (object9 instanceof uin) {
            object2 = this.l;
            object8 = new yod((uin)object9, bl3, (String)object8, bl4, (ajlt)object5, bl2);
            if (((yod)object8).f) {
                return ((yol)object2).a((fdjx)object, (yod)object8);
            }
            object9 = ((yod)object8).a;
            object7 = ((uin)object9).fm();
            if (object7 == null) {
                return ((yol)object2).a((fdjx)object, (yod)object8);
            }
            if (!((amxm)object7).b) {
                return new auxq(new yoi(((uin)object9).a(), (yol)object2, (yod)object8));
            }
            return new auxq(new yoe((yod)object8, (yol)object2));
        }
        if (object9 instanceof amvz) {
            return this.n.a((fdjx)object, new zcl((ajlt)object5, (amvz)object9, bl3, (String)object8, bl4));
        }
        if (object9 instanceof amuk) {
            object2 = this.p;
            object9 = new zdo((ajlt)object5, (amuk)object9, bl3, (String)object8, bl4);
            object5 = ((zdo)object9).e;
            object8 = ((amuk)object5).a;
            object7 = new ArrayList(fcva.p((Iterable)object8, 10));
            object4 = object8.iterator();
            while (object4.hasNext()) {
                object8 = (amux)object4.next();
                object7.add(((zds)object2).a.a((fdjx)object, new zcl(((zdo)object9).a, (amvz)object8, false, ((zdo)object9).c, ((zdo)object9).d)));
            }
            object8 = new ArrayList<dkxu>(fcva.p(object7, 10));
            object4 = object7.iterator();
            while (object4.hasNext()) {
                object6 = ((auyl)object4.next()).b();
                object6.getClass();
                object8.add((dkxu)object6);
            }
            int n = ((amuk)object5).b - 1;
            int n5 = n != 0 ? 232 : 120;
            object2 = n != 0 ? new dkuq((int)((Number)((zds)object2).d.b()).longValue(), (int)((Number)((zds)object2).e.b()).longValue()) : new dkuq((int)((Number)((zds)object2).b.b()).longValue(), (int)((Number)((zds)object2).c.b()).longValue());
            object5 = ((zdo)object9).c;
            object2 = new dkur((List)object8, n5, (dkuq)object2, ((zdo)object9).b, new dkuo(), new dkup(), (String)object5);
            return auyp.a(fdtg.b(new zdr(fcva.ao((Iterable)object7).toArray(new fdpl[0]), (dkur)object2), (fdjx)object, fdur.a, object2));
        }
        if (object9 instanceof amwk) {
            object = new ywz((amwk)object9, bl3, (String)object8, bl4, bl2, new ysg(this, (ajlt)object5), new ysh(this, (ajlt)object5));
            object2 = ((ywz)object).a.fm();
            if (object2 == null) {
                return new auxq(new yxa((ywz)object));
            }
            object2 = (amxm)object2;
            if (!((amxm)object2).b) {
                return new auxq(new yxb((ywz)object));
            }
            return auyp.b(new yxe(anov.a(((amxm)object2).a), (ywz)object), yxf.a((ywz)object, null));
        }
        if (this.w.a() && object9 instanceof ytn) {
            return ykk.a(this.u, new ytg((ytn)object9, bl3, (String)object8, bl4));
        }
        object = ((yrz)object2).g;
        object2 = f.j();
        object2.X(eksq.a, "BugleMessageView");
        object7 = (ekrd)object2.h("com/google/android/apps/messaging/conversation2/messagelist/message/bubble/content/MessageBubbleContentUiAdapterImpl", "createUnsupportedContentUiData", 570, "MessageBubbleContentUiAdapterImpl.kt");
        object2 = object9.b();
        object9 = object9.getClass();
        int n = fdcj.a;
        object7.D("Found unsupported message content type: %s, %s", object2, new fdbi((Class)object9));
        return new auxq(new ysi(this, (dkgv)((Object)object), bl, (String)object8, bl3));
    }

    /*
     * Unable to fully structure code
     */
    public final Object b(ajlt var1_1, fcxy var2_2) {
        block11: {
            block10: {
                block8: {
                    block9: {
                        block5: {
                            block6: {
                                block7: {
                                    if (!(var2_2 instanceof ysp)) ** GOTO lbl-1000
                                    var6_3 = (ysp)var2_2;
                                    var3_4 = var6_3.d;
                                    if ((var3_4 & -2147483648) != 0) {
                                        var6_3.d = var3_4 + -2147483648;
                                        var2_2 = var6_3;
                                    } else lbl-1000:
                                    // 2 sources

                                    {
                                        var2_2 = new ysp(this, (fcxy)var2_2);
                                    }
                                    var6_3 = var2_2.b;
                                    var7_5 = fcyl.a;
                                    var3_4 = var2_2.d;
                                    if (var3_4 == 0) break block5;
                                    if (var3_4 == 1) break block6;
                                    if (var3_4 != 2) break block7;
                                    var1_1 = var2_2.a;
                                    fctl.b(var6_3);
                                    break block8;
                                }
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            var1_1 = var2_2.a;
                            fctl.b(var6_3);
                            break block9;
                        }
                        fctl.b(var6_3);
                        if (var1_1.C() == 1) break block10;
                        var6_3 = eiju.g(eika.j(((aiul)this.q.b()).a.a(), new aitp(), (Executor)eoqg.a));
                        var6_3.getClass();
                        var2_2.a = var1_1;
                        var2_2.d = 1;
                        var6_3 = fdxs.c((ListenableFuture)var6_3, (fcxy)var2_2);
                        if (var6_3 == var7_5) break block11;
                    }
                    var6_3 = (Long)var6_3;
                    var4_6 = ykm.a((ajlt)var1_1);
                    if (var6_3.longValue() >= var4_6) break block10;
                    var6_3 = eiju.g(((aiul)this.q.b()).a.b(eiid.a(new aiuc(var4_6)), (Executor)eoqg.a));
                    var6_3.getClass();
                    var2_2.a = var1_1;
                    var2_2.d = 2;
                    if (fdxs.c((ListenableFuture)var6_3, (fcxy)var2_2) == var7_5) break block11;
                }
                if (ykm.r((ajlt)var1_1)) {
                    return cwmw.c;
                }
                return cwmw.b;
                break block11;
            }
            return cwmw.a;
        }
        return var7_5;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public final Object c(ajlt var1_1, fcxy var2_2) {
        block11: {
            block10: {
                block8: {
                    block9: {
                        if (!(var2_2 instanceof ysr)) ** GOTO lbl-1000
                        var4_3 = (ysr)var2_2;
                        var3_4 = var4_3.c;
                        if ((var3_4 & -2147483648) != 0) {
                            var4_3.c = var3_4 + -2147483648;
                            var2_2 = var4_3;
                        } else lbl-1000:
                        // 2 sources

                        {
                            var2_2 = new ysr(this, (fcxy)var2_2);
                        }
                        var4_3 = var2_2.a;
                        var5_5 = fcyl.a;
                        var3_4 = var2_2.c;
                        if (var3_4 == 0) break block8;
                        if (var3_4 != 1) break block9;
                        fctl.b(var4_3);
                        var1_1 /* !! */  = var4_3;
                        break block10;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(var4_3);
                var2_2.c = 1;
                var1_1 /* !! */  = this.b((ajlt)var1_1 /* !! */ , (fcxy)var2_2);
                if (var1_1 /* !! */  == var5_5) break block11;
            }
            var1_1 /* !! */  = (cwmw)var1_1 /* !! */ ;
            if (var1_1 /* !! */  == cwmw.b) {
                ((ains)((cwmv)this.s.b()).a.b()).c("Bugle.MessageAnimatedEmojis.Received.Count");
            } else if (var1_1 /* !! */  == cwmw.c) {
                ((ains)((cwmv)this.s.b()).a.b()).c("Bugle.MessageAnimatedEmojis.Sent.Count");
            }
            return fctx.a;
        }
        return var5_5;
    }

    public final void d(MessageId object) {
        object = new ysq(this, (MessageId)object, null);
        auvw.k(this.b, null, null, (fdat)object, 3);
    }
}
