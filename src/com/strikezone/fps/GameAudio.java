package com.strikezone.fps;

import android.content.Context;import android.media.*;
final class GameAudio{
 private final SoundPool pool;private final int[] guns=new int[5];private final int hit,down,reload,step,switchGun;private MediaPlayer ambient;private long lastStep;
 GameAudio(Context c){AudioAttributes aa=new AudioAttributes.Builder().setUsage(AudioAttributes.USAGE_GAME).setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION).build();pool=new SoundPool.Builder().setMaxStreams(12).setAudioAttributes(aa).build();guns[0]=pool.load(c,R.raw.pistol,1);guns[1]=pool.load(c,R.raw.smg,1);guns[2]=pool.load(c,R.raw.rifle,1);guns[3]=pool.load(c,R.raw.shotgun,1);guns[4]=pool.load(c,R.raw.sniper,1);hit=pool.load(c,R.raw.hit,1);down=pool.load(c,R.raw.enemy_down,1);reload=pool.load(c,R.raw.reload,1);step=pool.load(c,R.raw.step,1);switchGun=pool.load(c,R.raw.weapon_switch,1);ambient=MediaPlayer.create(c,R.raw.ambient);if(ambient!=null){ambient.setLooping(true);ambient.setVolume(.22f,.22f);}}
 void startAmbient(){if(ambient!=null&&!ambient.isPlaying())ambient.start();}void pauseAmbient(){if(ambient!=null&&ambient.isPlaying())ambient.pause();}
 void gun(int type){float v=type==4?.9f:type==3?.82f:.66f;pool.play(guns[type],v,v,3,0,1);}void botGun(int type,float pan){float l=.20f*(1-pan),r=.20f*(1+pan);pool.play(guns[type],l,r,0,0,.92f);}void hit(){pool.play(hit,.68f,.68f,2,0,1);}void down(){pool.play(down,.78f,.78f,2,0,1);}void reload(){pool.play(reload,.72f,.72f,1,0,1);}void switchGun(){pool.play(switchGun,.6f,.6f,1,0,1);}void step(){long n=System.currentTimeMillis();if(n-lastStep>320){lastStep=n;pool.play(step,.28f,.28f,0,0,.94f+(n%100)/900f);}}void release(){pool.release();if(ambient!=null){ambient.release();ambient=null;}}
}
