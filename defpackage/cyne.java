package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class cyne implements fdat {
    final /* synthetic */ cynm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cyne(cynm cynmVar) {
        this.a = cynmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0235  */
    @Override // defpackage.fdat
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        char c;
        char c2;
        String str;
        String str2;
        hml hmlVar = (hml) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && hmlVar.I()) {
            hmlVar.s();
        } else {
            cynm cynmVar = this.a;
            ico icoVar = ics.e;
            ixm ixmVarA = edl.a(ecr.c, ibw.j, hmlVar, 0);
            long jB = hmg.b(hmlVar);
            long j = jB ^ (jB >>> 32);
            hxi hxiVarN = hmlVar.N();
            ics icsVarB = icj.b(hmlVar, icoVar);
            fdae fdaeVar = jbb.a;
            hmlVar.M();
            hmlVar.x();
            if (hmlVar.H()) {
                hmlVar.j(fdaeVar);
            } else {
                hmlVar.z();
            }
            int i = (int) j;
            hsk.b(hmlVar, ixmVarA, jbb.e);
            hsk.b(hmlVar, hxiVarN, jbb.d);
            fdat fdatVar = jbb.f;
            if (hmlVar.H() || !fdbq.f(hmlVar.f(), Integer.valueOf(i))) {
                Integer numValueOf = Integer.valueOf(i);
                hmlVar.y(numValueOf);
                hmlVar.h(numValueOf, fdatVar);
            }
            hsk.b(hmlVar, icsVarB, jbb.c);
            dthx.b("Pending Reason:", null, glz.a(hmlVar).s, 0L, null, null, 0L, null, 0L, 2, false, 1, 0, null, jyq.y(glz.d(hmlVar).k, 0L, 0L, kcc.h, null, null, null, 0L, null, 0, 0, 0L, null, null, 0, 16777211), hmlVar, 6, 3120, 55290);
            int i2 = ((cynl) cynmVar).d;
            Integer numValueOf2 = Integer.valueOf(i2);
            numValueOf2.getClass();
            String str3 = "UNDEFINED";
            if (i2 == 0) {
                str2 = "UNDEFINED";
            } else {
                numValueOf2.getClass();
                if (i2 == 1) {
                    str2 = "APP";
                } else {
                    numValueOf2.getClass();
                    c = 2;
                    if (i2 == 2) {
                        str2 = "APP_STANDBY";
                        c2 = 3;
                    } else {
                        numValueOf2.getClass();
                        c2 = 3;
                        if (i2 == 3) {
                            str2 = "BACKGROUND_RESTRICTION";
                        } else {
                            numValueOf2.getClass();
                            if (i2 == 4) {
                                str2 = "CONSTRAINT_BATTERY_NOT_LOW";
                            } else {
                                numValueOf2.getClass();
                                if (i2 == 5) {
                                    str2 = "CONSTRAINT_CHARGING";
                                } else {
                                    numValueOf2.getClass();
                                    if (i2 == 6) {
                                        str2 = "CONSTRAINT_CONNECTIVITY";
                                    } else {
                                        numValueOf2.getClass();
                                        if (i2 == 7) {
                                            str2 = "CONSTRAINT_CONTENT_TRIGGER";
                                        } else {
                                            numValueOf2.getClass();
                                            if (i2 == 8) {
                                                str2 = "CONSTRAINT_DEVICE_IDLE";
                                            } else {
                                                numValueOf2.getClass();
                                                if (i2 == 9) {
                                                    str2 = "CONSTRAINT_MINIMUM_LATENCY";
                                                } else {
                                                    numValueOf2.getClass();
                                                    if (i2 == 10) {
                                                        str2 = "CONSTRAINT_PREFETCH";
                                                    } else {
                                                        numValueOf2.getClass();
                                                        if (i2 == 11) {
                                                            str2 = "CONSTRAINT_STORAGE_NOT_LOW";
                                                        } else {
                                                            numValueOf2.getClass();
                                                            if (i2 == 12) {
                                                                str2 = "DEVICE_STATE";
                                                            } else {
                                                                numValueOf2.getClass();
                                                                if (i2 == -1) {
                                                                    str = "EXECUTING";
                                                                } else {
                                                                    numValueOf2.getClass();
                                                                    if (i2 == -2) {
                                                                        str = "INVALID_JOB_ID";
                                                                    } else {
                                                                        numValueOf2.getClass();
                                                                        if (i2 == 13) {
                                                                            str = "JOB_SCHEDULER_OPTIMIZATION";
                                                                        } else {
                                                                            numValueOf2.getClass();
                                                                            if (i2 == 14) {
                                                                                str = "QUOTA";
                                                                            } else {
                                                                                numValueOf2.getClass();
                                                                                str = i2 == 15 ? "USER" : "UNKNOWN";
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                                str2 = str;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    jyq jyqVarY = jyq.y(glz.d(hmlVar).k, 0L, 0L, null, null, kbj.d, null, 0L, null, 0, 0, 0L, null, null, 0, 16777183);
                    dthx.b(str2, joj.a(icoVar, "Pause Reason"), glz.a(hmlVar).s, 0L, null, null, 0L, null, 0L, 2, false, 1, 0, null, jyqVarY, hmlVar, 48, 3120, 55288);
                    numValueOf2.getClass();
                    if (i2 != 0) {
                        numValueOf2.getClass();
                        if (i2 == 1) {
                            str3 = "The app is in a state that prevents the job from running";
                        } else {
                            numValueOf2.getClass();
                            if (i2 == 2) {
                                str3 = "The current standby bucket prevents the job from running";
                            } else {
                                numValueOf2.getClass();
                                if (i2 == 3) {
                                    str3 = "The app is restricted from running in the background";
                                } else {
                                    numValueOf2.getClass();
                                    if (i2 == 4) {
                                        str3 = "The requested battery-not-low constraint is not satisfied";
                                    } else {
                                        numValueOf2.getClass();
                                        if (i2 == 5) {
                                            str3 = "The requested charging constraint is not satisfied";
                                        } else {
                                            numValueOf2.getClass();
                                            if (i2 == 6) {
                                                str3 = "The requested connectivity constraint is not satisfied";
                                            } else {
                                                numValueOf2.getClass();
                                                if (i2 == 7) {
                                                    str3 = "The requested content trigger constraint is not satisfied";
                                                } else {
                                                    numValueOf2.getClass();
                                                    if (i2 == 8) {
                                                        str3 = "The requested idle constraint is not satisfied";
                                                    } else {
                                                        numValueOf2.getClass();
                                                        if (i2 == 9) {
                                                            str3 = "The minimum latency has not transpired";
                                                        } else {
                                                            numValueOf2.getClass();
                                                            if (i2 == 10) {
                                                                str3 = "The system's estimate of when the app will be launched is far away enough to warrant delaying this job";
                                                            } else {
                                                                numValueOf2.getClass();
                                                                if (i2 == 11) {
                                                                    str3 = "The requested storage-not-low constraint is not satisfied";
                                                                } else {
                                                                    numValueOf2.getClass();
                                                                    if (i2 == 12) {
                                                                        str3 = "The job is being deferred due to the device state";
                                                                    } else {
                                                                        numValueOf2.getClass();
                                                                        if (i2 == -2) {
                                                                            str3 = "The job doesn't exist";
                                                                        } else {
                                                                            numValueOf2.getClass();
                                                                            if (i2 == 13) {
                                                                                str3 = "JobScheduler thinks it can defer this job to a more optimal running time";
                                                                            } else {
                                                                                numValueOf2.getClass();
                                                                                if (i2 == 14) {
                                                                                    str3 = "The app has consumed all of its current quota";
                                                                                } else {
                                                                                    numValueOf2.getClass();
                                                                                    str3 = i2 == 15 ? "JobScheduler is respecting one of the user's actions (eg. force stop or adb shell commands) to defer this job" : "Something went wrong";
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    String str4 = str3;
                    dthx.b(str4, joj.a(icoVar, "Pause Description"), glz.a(hmlVar).s, 0L, null, null, 0L, null, 0L, 2, false, 3, 0, null, glz.d(hmlVar).k, hmlVar, 48, 3120, 55288);
                    hmlVar.n();
                }
            }
            c2 = 3;
            c = 2;
            jyq jyqVarY2 = jyq.y(glz.d(hmlVar).k, 0L, 0L, null, null, kbj.d, null, 0L, null, 0, 0, 0L, null, null, 0, 16777183);
            dthx.b(str2, joj.a(icoVar, "Pause Reason"), glz.a(hmlVar).s, 0L, null, null, 0L, null, 0L, 2, false, 1, 0, null, jyqVarY2, hmlVar, 48, 3120, 55288);
            numValueOf2.getClass();
            if (i2 != 0) {
            }
            String str42 = str3;
            dthx.b(str42, joj.a(icoVar, "Pause Description"), glz.a(hmlVar).s, 0L, null, null, 0L, null, 0L, 2, false, 3, 0, null, glz.d(hmlVar).k, hmlVar, 48, 3120, 55288);
            hmlVar.n();
        }
        return fctx.a;
    }
}
