let startTime;
let attempts = 0;
let maxAttempts = 5;

// Call backend API to get new scrambled word
async function startGame() {
    try {
        const response = await fetch('/api/newgame');
        const data = await response.json();
        
        // Display the scrambled word from backend
        document.getElementById('scrambled-word').innerText = data.scrambledWord;
        
        // Reset attempts
        attempts = 0;
        
        // Start frontend timer for display
        startTime = Date.now();
        
        // Clear previous result
        document.getElementById('result').innerHTML = 'Complete! You solved it in __ seconds!';
        document.getElementById('result').style.color = '#ffffff';
        
        // Re-enable input
        document.getElementById('answer').value = '';
        document.getElementById('answer').disabled = false;
        document.querySelector('.submit-btn').disabled = false;
        
    } catch (error) {
        console.error('Error starting game:', error);
        document.getElementById('scrambled-word').innerText = 'Error loading game';
    }
}

// Call backend API to check answer
async function checkAnswer() {
    let answer = document.getElementById('answer').value.trim();
    
    if (!answer) {
        alert('Please type an answer!');
        return;
    }
    
    attempts++;
    
    try {
        const response = await fetch('/api/checkanswer', {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json',
            },
            body: JSON.stringify({ guess: answer })
        });
        
        const data = await response.json();
        
        if (data.correct) {
            // Correct answer!
            document.getElementById('result').innerHTML = 
                `✓ CORRECT in ${data.timeSeconds} seconds on attempt ${attempts}/${maxAttempts}!<br><br>${data.rating}`;
            document.getElementById('result').style.color = '#5cff5c';
            
            // Disable after correct answer
            document.getElementById('answer').disabled = true;
            document.querySelector('.submit-btn').disabled = true;
            
        } else {
            // Wrong answer
            if (attempts >= maxAttempts) {
                // No more attempts
                document.getElementById('result').innerHTML = 
                    `Out of attempts! The word was: ${data.correctWord}<br>Time: ${data.timeSeconds} seconds`;
                document.getElementById('result').style.color = '#ff6b6b';
                
                // Disable input
                document.getElementById('answer').disabled = true;
                document.querySelector('.submit-btn').disabled = true;
            } else {
                // Still have attempts left
                document.getElementById('result').innerHTML = 
                    `✗ Wrong! Try again. (Attempt ${attempts}/${maxAttempts})`;
                document.getElementById('result').style.color = '#ff6b6b';
                
                // Clear input for next attempt
                document.getElementById('answer').value = '';
                document.getElementById('answer').focus();
            }
        }
        
    } catch (error) {
        console.error('Error checking answer:', error);
        
        // If backend fails, use frontend-only fallback
        document.getElementById('result').innerHTML = 
            `⚠️ Backend connection failed. Using local checking...<br>Attempt ${attempts}/${maxAttempts}`;
        document.getElementById('result').style.color = '#ffaa00';
        
        if (attempts >= maxAttempts) {
            document.getElementById('answer').disabled = true;
            document.querySelector('.submit-btn').disabled = true;
        }
    }
}

// Allow Enter key to submit
document.addEventListener('DOMContentLoaded', function() {
    const input = document.getElementById('answer');
    if (input) {
        input.addEventListener('keypress', function(e) {
            if (e.key === 'Enter') {
                checkAnswer();
            }
        });
    }
});

// Start game when page loads
window.onload = startGame;