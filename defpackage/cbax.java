package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.List;
import java.util.regex.Pattern;

/* compiled from: PG */
/* loaded from: classes7.dex */
final class cbax extends BroadcastReceiver {
    final /* synthetic */ cbay a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cbax(cbay cbayVar) {
        this.a = cbayVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, final Intent intent) {
        cbay cbayVar = this.a;
        eieh eiehVarC = cbayVar.e.c("dump_pwq_state", "com/google/android/apps/messaging/shared/datamodel/workqueue/WorkQueueDebugger$2", "onReceive", 360);
        try {
            eijx.f(new Runnable() { // from class: cbaw
                /* JADX DEBUG: Another duplicated slice has different insns count: {[GOTO]}, finally: {[GOTO, THROW, INVOKE, MOVE_EXCEPTION, THROW, INVOKE, MOVE_EXCEPTION] complete} */
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
                /* JADX WARN: Removed duplicated region for block: B:105:0x0245  */
                /* JADX WARN: Removed duplicated region for block: B:38:0x0092  */
                /* JADX WARN: Removed duplicated region for block: B:40:0x0096  */
                /* JADX WARN: Removed duplicated region for block: B:42:0x009d A[Catch: all -> 0x02c8, TryCatch #1 {all -> 0x02c8, blocks: (B:3:0x0013, B:5:0x002c, B:47:0x00cf, B:49:0x00d7, B:50:0x0113, B:57:0x0147, B:72:0x01cd, B:73:0x01d2, B:77:0x01dd, B:78:0x01e5, B:80:0x01eb, B:116:0x0255, B:117:0x0269, B:118:0x027c, B:119:0x028f, B:120:0x02a3, B:125:0x02be, B:130:0x02c7, B:129:0x02c4, B:56:0x013d, B:6:0x0033, B:41:0x0098, B:43:0x00a6, B:45:0x00b0, B:46:0x00c6, B:42:0x009d, B:126:0x02bf, B:75:0x01d5, B:76:0x01dc, B:60:0x0153, B:64:0x0163, B:66:0x0178, B:67:0x018b, B:70:0x01a4, B:54:0x0138), top: B:136:0x0013, inners: #0, #2, #3, #4 }] */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final void run() {
                    char c;
                    int i;
                    char c2;
                    Pattern pattern;
                    cbay cbayVar2;
                    boolean z;
                    cbav cbavVar = new cbav();
                    Intent intent2 = intent;
                    cbay cbayVar3 = this.a.a;
                    cbbj cbbjVar = cbayVar3.d;
                    try {
                        HashMap map = new HashMap();
                        String stringExtra = intent2.getStringExtra("cmd");
                        if (stringExtra == null) {
                            cbavVar.b("no value for 'cmd' found");
                        } else {
                            int iHashCode = stringExtra.hashCode();
                            if (iHashCode == -231606213) {
                                if (stringExtra.equals("madstacks")) {
                                    c = 6;
                                }
                                switch (c) {
                                }
                            } else if (iHashCode == 3198) {
                                if (stringExtra.equals("db")) {
                                    c = 2;
                                }
                                switch (c) {
                                }
                            } else if (iHashCode == 3251) {
                                if (stringExtra.equals("ex")) {
                                    c = 1;
                                }
                                switch (c) {
                                }
                            } else if (iHashCode == 3329) {
                                if (stringExtra.equals("hi")) {
                                    c = 4;
                                }
                                switch (c) {
                                }
                            } else if (iHashCode == 3798) {
                                if (stringExtra.equals("wm")) {
                                    c = 3;
                                }
                                switch (c) {
                                }
                            } else if (iHashCode != 96673) {
                                c = (iHashCode == 3198785 && stringExtra.equals("help")) ? (char) 0 : (char) 65535;
                                switch (c) {
                                    case 0:
                                    case 1:
                                    case 2:
                                    case 3:
                                    case 4:
                                    case 5:
                                    case 6:
                                        map.put(stringExtra, new Object());
                                        break;
                                    default:
                                        List listI = ejxk.b('=').i(stringExtra);
                                        if (listI.size() != 2) {
                                            map.put((String) listI.get(0), Pattern.compile((String) listI.get(1), 2));
                                            break;
                                        } else {
                                            cbavVar.b("unable to parse ".concat(stringExtra));
                                            break;
                                        }
                                }
                            } else {
                                if (stringExtra.equals("all")) {
                                    c = 5;
                                }
                                switch (c) {
                                }
                            }
                        }
                        if (map.containsKey("help")) {
                            cbavVar.b("--es cmd cmd1,cmd2,x=y,a=b");
                            cbavVar.b("commands:");
                            cbavVar.b("historySize=N");
                            cbavVar.b("typeFilter=regexp");
                            cbavVar.b("operationFilter=regexp");
                            cbavVar.b("hi (show history)");
                            cbavVar.b("ex (show execution state)");
                            cbavVar.b("db (show database)");
                            cbavVar.b("wm (show workmanager)");
                            cbavVar.b("all (shortcut for hi,ex,db,wm)");
                            cbavVar.b("madstacks (include stack traces with history)");
                            cbavVar.b("");
                        }
                        Pattern pattern2 = (Pattern) map.get("typeFilter");
                        Pattern pattern3 = (Pattern) map.get("operationFilter");
                        boolean zContainsKey = map.containsKey("madstacks");
                        String str = (String) map.get("history");
                        try {
                            i = Integer.parseInt(str == null ? "-1" : str);
                        } catch (Throwable unused) {
                            cbavVar.b(a.v(str, "invalid history size: "));
                            i = -1;
                        }
                        cbavVar.b("******* PWQ State Dump *******");
                        caxv caxvVarA = cbavVar.a();
                        if (i != -1) {
                            try {
                                cbavVar.b(a.g(i, "reset history size to "));
                            } finally {
                            }
                        }
                        if (pattern2 != null) {
                            cbavVar.b("type filter: " + pattern2.pattern());
                        }
                        if (pattern3 != null) {
                            cbavVar.b("operation filter: " + pattern3.pattern());
                        }
                        cbavVar.b(a.r(zContainsKey, "include stacks: "));
                        String[] strArr = {"ex", "db", "wm", "hi"};
                        for (int i2 = 0; i2 < 4; i2++) {
                            String str2 = strArr[i2];
                            cbavVar.b("section " + str2 + ": " + map.containsKey(str2));
                        }
                        caxvVarA.close();
                        synchronized (cbbjVar.d) {
                            if (i > 0) {
                                cbbjVar.e = new ekea(i);
                            }
                        }
                        for (String str3 : map.keySet()) {
                            int iHashCode2 = str3.hashCode();
                            if (iHashCode2 != 3198) {
                                if (iHashCode2 != 3251) {
                                    if (iHashCode2 != 3329) {
                                        if (iHashCode2 != 3798) {
                                            c2 = (iHashCode2 == 96673 && str3.equals("all")) ? (char) 4 : (char) 65535;
                                        } else if (str3.equals("wm")) {
                                            c2 = 2;
                                        }
                                    } else if (str3.equals("hi")) {
                                        c2 = 3;
                                    }
                                } else if (str3.equals("ex")) {
                                    c2 = 0;
                                }
                            } else if (str3.equals("db")) {
                                c2 = 1;
                            }
                            if (c2 == 0) {
                                pattern = pattern2;
                                cbayVar2 = cbayVar3;
                                z = zContainsKey;
                                cbayVar2.a(cbavVar, EnumSet.of(cazh.DUMP_EXECUTION), z, pattern, pattern3);
                            } else if (c2 == 1) {
                                pattern = pattern2;
                                cbayVar2 = cbayVar3;
                                z = zContainsKey;
                                cbayVar2.a(cbavVar, EnumSet.of(cazh.DUMP_DB), z, pattern, pattern3);
                            } else if (c2 == 2) {
                                pattern = pattern2;
                                cbayVar2 = cbayVar3;
                                z = zContainsKey;
                                cbayVar2.a(cbavVar, EnumSet.of(cazh.DUMP_WM), z, pattern, pattern3);
                            } else if (c2 == 3) {
                                z = zContainsKey;
                                pattern = pattern2;
                                cbayVar2 = cbayVar3;
                                cbayVar2.a(cbavVar, EnumSet.of(cazh.DUMP_HISTORY), z, pattern, pattern3);
                            } else if (c2 == 4) {
                                z = zContainsKey;
                                pattern = pattern2;
                                cbayVar2 = cbayVar3;
                                cbayVar2.a(cbavVar, EnumSet.allOf(cazh.class), z, pattern, pattern3);
                            }
                            cbayVar3 = cbayVar2;
                            zContainsKey = z;
                            pattern2 = pattern;
                        }
                    } catch (Throwable th) {
                        cbavVar.b("got throwable ".concat(th.toString()));
                    }
                }
            }, cbayVar.c);
            eiehVarC.close();
        } catch (Throwable th) {
            try {
                eiehVarC.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }
}
