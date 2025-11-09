let mediaRecorder;
let audioChunks = [];
const recordButton = document.getElementById('recordButton');

recordButton.addEventListener('click', toggleRecording);

async function toggleRecording() {
    if (mediaRecorder && mediaRecorder.state === 'recording') {
        // Stop the recording
        mediaRecorder.stop();
        recordButton.textContent = '🎤 Record Audio';
        recordButton.style.backgroundColor = ''; // Reset button style
    } else {
        // Start the recording
        if (!navigator.mediaDevices || !navigator.mediaDevices.getUserMedia) {
            alert('Your browser does not support audio recording.');
            return;
        }
        try {
            const stream = await navigator.mediaDevices.getUserMedia({ audio: true });
            mediaRecorder = new MediaRecorder(stream);

            mediaRecorder.ondataavailable = (event) => {
                audioChunks.push(event.data);
            };

            mediaRecorder.onstop = async () => {
                const audioBlob = new Blob(audioChunks, { type: 'audio/wav' });
                audioChunks = []; // Clear chunks for the next recording

                // You can process the audioBlob here, e.g., send it to the server
                processAudioBlob(audioBlob);
            };

            mediaRecorder.start();
            recordButton.textContent = '⏹ Stop Recording';
            recordButton.style.backgroundColor = 'red'; // Indicate recording
        } catch (error) {
            console.error('Error accessing audio devices:', error);
            alert('Could not start recording.');
        }
    }
}

function processAudioBlob(audioBlob) {
    // Example: Convert Blob to File and simulate file input
    const file = new File([audioBlob], 'recordedAudio.wav', { type: 'audio/wav' });

    // Trigger file processing (reuse the processAudio function)
    processAudio({ target: { files: [file] } });
}
