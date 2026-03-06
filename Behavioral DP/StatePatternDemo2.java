// Step 1: State Interface
interface MusicPlayer {
    void pressPlay(MusicPlayerContext player);
    void pressPause(MusicPlayerContext player);
    void pressStop(MusicPlayerContext player);
}

// Step 2: Concrete States

class PlayingState implements MusicPlayer {
    public void pressPlay(MusicPlayerContext player) {
        System.out.println("Music already Playing");
    }

    public void pressPause(MusicPlayerContext player) {
        System.out.println("Now music is paused");
        player.setState(new PauseState());
    }

    public void pressStop(MusicPlayerContext player) {
        System.out.println("Now music is stopped");
        player.setState(new StopState());
    }
}

class PauseState implements MusicPlayer {
    public void pressPlay(MusicPlayerContext player) {
        System.out.println("Resume Music");
        player.setState(new PlayingState());
    }

    public void pressPause(MusicPlayerContext player) {
        System.out.println("Music already paused");
    }

    public void pressStop(MusicPlayerContext player) {
        System.out.println("Now music is stopped from pause");
        player.setState(new StopState());
    }
}

class StopState implements MusicPlayer {
    public void pressPlay(MusicPlayerContext player) {
        System.out.println("Start Music");
        player.setState(new PlayingState());
    }

    public void pressPause(MusicPlayerContext player) {
        System.out.println("Can't pause, music is stopped");
    }

    public void pressStop(MusicPlayerContext player) {
        System.out.println("Music already stopped");
    }
}

// Step 3: Context Class

class MusicPlayerContext {
    private MusicPlayer state;   // FIXED

    public MusicPlayerContext() {
        state = new StopState(); // initial state
    }

    public void setState(MusicPlayer state) { // FIXED
        this.state = state;
    }

    public void pressPlay() {
        state.pressPlay(this);
    }

    public void pressPause() {
        state.pressPause(this);
    }

    public void pressStop() {
        state.pressStop(this);
    }
}

// Step 4: Main Class

public class StatePatternDemo2 {
    public static void main(String[] args) {

        MusicPlayerContext MPC = new MusicPlayerContext();

        MPC.pressPlay();
        MPC.pressPlay();
        MPC.pressPause();
        MPC.pressStop();
    }
}
