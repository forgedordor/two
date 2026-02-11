package defpackage;

import android.content.ContentValues;
import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.os.PowerManager;
import android.provider.Telephony;
import android.text.TextUtils;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.google.android.apps.messaging.R;
import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import com.google.android.ims.rcsservice.chatsession.message.ConversationSuggestion;
import j$.util.function.Consumer$CC;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class cxsn extends cqdj {
    public static final /* synthetic */ int y = 0;
    final /* synthetic */ ProgressBar a;
    final /* synthetic */ int b;
    final /* synthetic */ TextView c;
    final /* synthetic */ int k;
    final /* synthetic */ String l;
    final /* synthetic */ cmot m;
    final /* synthetic */ Map n;
    final /* synthetic */ int o;
    final /* synthetic */ Random p;
    final /* synthetic */ long q;
    final /* synthetic */ String r;
    final /* synthetic */ String[] s;
    final /* synthetic */ long t;
    final /* synthetic */ Context u;
    final /* synthetic */ Context v;
    final /* synthetic */ int w;
    final /* synthetic */ cxsp x;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cxsn(cxsp cxspVar, ProgressBar progressBar, int i, TextView textView, int i2, String str, cmot cmotVar, Map map, int i3, Random random, long j, String str2, String[] strArr, long j2, Context context, Context context2, int i4) {
        super("Bugle.Async.Debug.createFakeTelephonyConversations.Duration", null);
        this.a = progressBar;
        this.b = i;
        this.c = textView;
        this.k = i2;
        this.l = str;
        this.m = cmotVar;
        this.n = map;
        this.o = i3;
        this.p = random;
        this.q = j;
        this.r = str2;
        this.s = strArr;
        this.t = j2;
        this.u = context;
        this.v = context2;
        this.w = i4;
        this.x = cxspVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final Integer c() {
        Map map = this.n;
        return (Integer) map.keySet().toArray()[this.p.nextInt(map.size())];
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r27v0, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r27v1, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r27v3, resolved type: boolean */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:57:0x02f7 A[Catch: all -> 0x0388, TryCatch #1 {all -> 0x0388, blocks: (B:38:0x022a, B:39:0x0285, B:41:0x0288, B:48:0x0298, B:55:0x02f1, B:57:0x02f7, B:59:0x031f, B:60:0x032f, B:61:0x033c, B:47:0x0291, B:49:0x02b9, B:51:0x02cc, B:53:0x02d6, B:54:0x02e7, B:62:0x034d, B:64:0x035b, B:66:0x036f, B:67:0x037b), top: B:80:0x022a }] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x033c A[SYNTHETIC] */
    @Override // defpackage.cqdj
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected final /* synthetic */ Object a(Object[] objArr) throws Throwable {
        PowerManager.WakeLock wakeLock;
        int i;
        int iIntValue;
        int i2;
        int i3;
        ceah ceahVar;
        int iIntValue2;
        int i4;
        String strReplace;
        int i5;
        int i6;
        ceah ceahVarA;
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        cxsp cxspVar = this.x;
        PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) cxspVar.i.b()).newWakeLock(6, "Bugle:createFakeTelephonyConversations");
        long millis = TimeUnit.MINUTES.toMillis(1L);
        int i7 = this.b;
        wakeLockNewWakeLock.acquire((i7 * 100) + millis);
        int i8 = 0;
        int i9 = 0;
        while (true) {
            try {
                i = this.k;
                iIntValue = 1;
                if (i9 >= i) {
                    break;
                }
                String str = this.l;
                if (str == null) {
                    str = String.format(Locale.US, "555555%04d", Integer.valueOf(i9));
                }
                long jF = this.m.f(cmmo.d, str);
                Integer numValueOf = Integer.valueOf(i9);
                map.put(numValueOf, str);
                map2.put(numValueOf, Long.valueOf(jF));
                i9++;
            } catch (Throwable th) {
                th = th;
                wakeLock = wakeLockNewWakeLock;
            }
        }
        int i10 = -1;
        int i11 = 0;
        int i12 = -1;
        while (i11 < i7) {
            if (i12 == i10) {
                int i13 = i8;
                while (i13 < i) {
                    this.n.put(Integer.valueOf(i13), 0);
                    i13++;
                    i8 = i8;
                }
                i2 = i8;
                this.n.put(0, Integer.valueOf(iIntValue));
                i4 = i2;
                i3 = iIntValue;
                ceahVar = null;
            } else {
                i2 = i8;
                Map map3 = this.n;
                Integer numValueOf2 = Integer.valueOf(i12);
                Integer num = (Integer) map3.get(numValueOf2);
                num.getClass();
                i3 = iIntValue;
                ceahVar = null;
                if (num.intValue() == this.o) {
                    map3.remove(numValueOf2);
                    Integer numC = c();
                    iIntValue2 = numC.intValue();
                    num = (Integer) map3.get(numC);
                    num.getClass();
                } else {
                    if (this.p.nextDouble() <= 0.03d) {
                        Integer numC2 = c();
                        iIntValue2 = numC2.intValue();
                        num = (Integer) map3.get(numC2);
                        num.getClass();
                    }
                    map3.put(Integer.valueOf(i12), Integer.valueOf(num.intValue() + 1));
                    iIntValue = num.intValue() + 1;
                    i4 = i12;
                }
                i12 = iIntValue2;
                map3.put(Integer.valueOf(i12), Integer.valueOf(num.intValue() + 1));
                iIntValue = num.intValue() + 1;
                i4 = i12;
            }
            Integer numValueOf3 = Integer.valueOf(i4);
            String str2 = (String) map.get(numValueOf3);
            str2.getClass();
            Long l = (Long) map2.get(numValueOf3);
            l.getClass();
            long jLongValue = l.longValue();
            long j = this.q;
            HashMap map4 = map;
            HashMap map5 = map2;
            long j2 = i11;
            long j3 = cxsp.a;
            Long.signum(j2);
            long j4 = j + (j2 * j3);
            String str3 = this.r;
            if (TextUtils.isEmpty(str3)) {
                Locale locale = Locale.US;
                String[] strArr = this.s;
                Random random = this.p;
                String str4 = strArr[random.nextInt(26)];
                String str5 = strArr[random.nextInt(26)];
                String str6 = strArr[random.nextInt(26)];
                String str7 = strArr[random.nextInt(26)];
                String str8 = strArr[random.nextInt(26)];
                Object[] objArr2 = new Object[5];
                objArr2[i2] = str4;
                objArr2[i3] = str5;
                objArr2[2] = str6;
                objArr2[3] = str7;
                objArr2[4] = str8;
                strReplace = String.format(locale, "%s %s %s %s %s", objArr2);
            } else {
                strReplace = str3.replace("$M", String.valueOf(iIntValue)).replace("$C", String.valueOf(i4 + 1)).replace("$U", UUID.randomUUID().toString());
            }
            ContentValues contentValuesA = cxsp.a(str2, strReplace, j4, jLongValue, this.t, iIntValue % 2 != 0 ? i3 : i2, true, true);
            Integer numValueOf4 = Integer.valueOf(i11);
            Integer numValueOf5 = Integer.valueOf(i7);
            Object[] objArr3 = new Object[2];
            objArr3[i2] = numValueOf4;
            objArr3[i3] = numValueOf5;
            cqca.m("Bugle", "Prepared fake message %d of %d", objArr3);
            if (iIntValue % 10 == 0) {
                Context context = this.u;
                ArrayList arrayList = new ArrayList(ekgb.r(str2));
                MessageCoreData messageCoreDataH = cxspVar.b.h(ConversationSuggestion.SUGGESTION_PROPERTY_WEB_URI, "123", aofa.b("1234"), new ConversationIdType(99L), false, 100, null, "transactionId", 130, "The world's most interesting message", true, true, 123L, 0, 0L, 0L, 0L, "hello", bvdz.VERIFICATION_NA, 0L);
                elha elhaVar = elha.FULLSCREEN_CAMERA;
                Resources resources = context.getResources();
                wakeLock = wakeLockNewWakeLock;
                try {
                    Uri uriBuild = new Uri.Builder().scheme("android.resource").authority(resources.getResourcePackageName(R.drawable.quantum_ic_account_circle_googblue_24)).appendPath(resources.getResourceTypeName(R.drawable.quantum_ic_account_circle_googblue_24)).appendPath(resources.getResourceEntryName(R.drawable.quantum_ic_account_circle_googblue_24)).build();
                    bahv bahvVar = cxspVar.c;
                    bahx bahxVarD = bahy.D();
                    i5 = i4;
                    ((bacm) bahxVarD).b = "caption";
                    ((bacm) bahxVarD).c = "image/png";
                    ((bacm) bahxVarD).d = uriBuild;
                    ((bacm) bahxVarD).e = uriBuild;
                    bahxVarD.p(128);
                    bahxVarD.i(128);
                    bahxVarD.n(elhaVar);
                    messageCoreDataH.aM(bahvVar.c(bahxVarD.q()));
                    messageCoreDataH.aM(bahvVar.i("Now is the time for all men to come to the aid of their country."));
                    try {
                        i6 = -1;
                    } catch (cqbh e) {
                        e = e;
                        i6 = -1;
                    }
                    try {
                        ceahVarA = cxspVar.d.a(context, messageCoreDataH, -1);
                    } catch (cqbh e2) {
                        e = e2;
                        cqca.h("Bugle", e, "PduUtils.makePduBody");
                        ceahVarA = ceahVar;
                        cmqj cmqjVar = (cmqj) cxspVar.e.b();
                        ceahVarA.getClass();
                        cmqjVar.W(context, arrayList, messageCoreDataH, ceahVarA, jLongValue, -1, str2, j4);
                        if (i11 % this.w != 0) {
                        }
                        i11++;
                        i8 = i2;
                        i10 = i6;
                        map = map4;
                        iIntValue = i3;
                        map2 = map5;
                        wakeLockNewWakeLock = wakeLock;
                        i12 = i5;
                    }
                    cmqj cmqjVar2 = (cmqj) cxspVar.e.b();
                    ceahVarA.getClass();
                    cmqjVar2.W(context, arrayList, messageCoreDataH, ceahVarA, jLongValue, -1, str2, j4);
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        wakeLock.release();
                    } catch (RuntimeException unused) {
                    }
                    throw th;
                }
            } else {
                wakeLock = wakeLockNewWakeLock;
                i5 = i4;
                i6 = -1;
                final Uri uriInsert = this.v.getContentResolver().insert(Telephony.Sms.Inbox.CONTENT_URI, contentValuesA);
                if (uriInsert != null) {
                    cxsp cxspVar2 = this.x;
                    if (cxspVar2.m.a()) {
                        ((awlc) cxspVar2.n.b()).d(new Consumer() { // from class: cxsk
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Consumer
                            /* renamed from: accept */
                            public final void z(Object obj) {
                                int i14 = cxsn.y;
                                ((cmvv) obj).j(uriInsert);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                                return Consumer$CC.$default$andThen(this, consumer);
                            }
                        });
                    } else {
                        cxspVar2.l.ifPresent(new Consumer() { // from class: cxsl
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Consumer
                            /* renamed from: accept */
                            public final void z(Object obj) {
                                int i14 = cxsn.y;
                                ((cmvv) obj).j(uriInsert);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                                return Consumer$CC.$default$andThen(this, consumer);
                            }
                        });
                    }
                }
            }
            if (i11 % this.w != 0) {
                Integer numValueOf6 = Integer.valueOf(i11);
                Integer numValueOf7 = Integer.valueOf(this.b);
                Integer[] numArr = new Integer[2];
                numArr[i2] = numValueOf6;
                numArr[i3] = numValueOf7;
                publishProgress(numArr);
                if (((Boolean) ((cczi) cmqf.a.get()).e()).booleanValue()) {
                    ((cmqf) this.x.j.b()).l(enqq.FAKE_MESSAGE_GENERATOR);
                } else {
                    ((cmqf) this.x.j.b()).h();
                }
            }
            i11++;
            i8 = i2;
            i10 = i6;
            map = map4;
            iIntValue = i3;
            map2 = map5;
            wakeLockNewWakeLock = wakeLock;
            i12 = i5;
        }
        PowerManager.WakeLock wakeLock2 = wakeLockNewWakeLock;
        fcsu fcsuVar = this.x.j;
        if (fcsuVar.b() != null) {
            if (((Boolean) ((cczi) cmqf.a.get()).e()).booleanValue()) {
                ((cmqf) fcsuVar.b()).l(enqq.FAKE_MESSAGE_GENERATOR);
            } else {
                ((cmqf) fcsuVar.b()).h();
            }
        }
        try {
            wakeLock2.release();
        } catch (RuntimeException unused2) {
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: onProgressUpdate([Ljava/lang/Object;)V */
    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final void onProgressUpdate(Integer... numArr) {
        ProgressBar progressBar;
        TextView textView;
        if (numArr == null || numArr.length < 2 || (progressBar = this.a) == null || (textView = this.c) == null) {
            return;
        }
        Integer num = numArr[0];
        int iIntValue = num.intValue();
        Integer num2 = numArr[1];
        textView.setText(iIntValue < num2.intValue() ? String.format(Locale.US, "Progress... %d/%d msgs", num, num2) : "Progress... done!");
        progressBar.setProgress(iIntValue, true);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cqdj
    protected final /* bridge */ /* synthetic */ void d(Object obj) {
        Integer numValueOf = Integer.valueOf(this.b);
        onProgressUpdate(numValueOf, numValueOf);
        this.x.k.j("Telephony DB populated. Now syncing...");
        ecem.d(new Runnable() { // from class: cxsm
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.lang.Runnable
            public final void run() {
                ((cmqf) this.a.x.j.b()).k(enqq.FAKE_MESSAGE_GENERATOR);
            }
        }, 5000L);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.os.AsyncTask
    protected final void onPreExecute() {
        ProgressBar progressBar = this.a;
        if (progressBar != null) {
            progressBar.setMax(this.b);
        }
        onProgressUpdate(0, Integer.valueOf(this.b));
    }
}
